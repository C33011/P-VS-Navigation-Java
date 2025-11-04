import java.util.ArrayList;
import java.util.List;

public class Variance { 
    // Goal for this class: Create an abstract data type that represents each cell in the array
    /*
     * Contains the following information:
     * - Variance subtype (Intangible, Tangible, Deep, Flat, Terminal)
     * - If tangible, what kind? (possible types: ruin, corridor, chamber, fringe, fog, glitch, path)
     * - events: (int) event possibility percentage, (String) Event name and information
     * - Intangible is the default, undiscovered type. A variance (cell) becomes tangible when it is entered (explored) and becomes a certain subtype based on a given percent.
     * - Variances with the deep subtype act as an entrance to a substratum array. substratum not implemented yet. Only ruin and fringe variances can be deep
     * - Variances with the flat subtype are cells that can only lead to other variances in the same stratum (Corridor, chamber, fog, glitch, and path)
     * - Terminal variances are tough to implement. Has no function for now.
     * - For events, draw from an existing list with probabilities for each type
     * - Plan for ADT - create getters and setters for each attribute, have a way to dynamically create each 
     * 
     * EXAMPLE FROM SAM'S CARD SCRIPT FOR FUTURE REFERENCE:
     * @abstract class CardData:
	## upgrade level as int
	var upgrade_index : int = 0
	
	## string card name, index 0 is base name, subsequent entries are upgraded names
	var names : Array
	
	## string description of the effect, index 0 is base effect, subsequent entries are upgraded effects
	var effects : Array
		
	## string, index 0 is flavor text A, subsequent are B, C, etc
	var flavor_texts : Array
	
	## found in asset/cardart, index 0 is base image name, subsequent entries are upgraded image names
	var image_names : Array 
	
	## item/physical/psychic/summon/scan
	var type_name : String
	
	## subtype name
	var subtype_name : String
	
	## can the card be played according to the current game state
	func can_be_played() -> bool:
		return false
		
	## execute the cards effect
	func on_play(c : Card) -> void:
		return
		
	const IMAGE_PATH = "res://game/resource/asset/cardart/"
	
	func item_load(c : Card) -> void:
		c.name_label.text = names[upgrade_index]
		
		
		c.effect_label.text = effects[upgrade_index]
		
		c.subtype_label.text = subtype_name
		
		var path = IMAGE_PATH + image_names[upgrade_index]
		var load_this_image = load(path)
		c.image.texture = load_this_image if load_this_image else AbsoluteTruths.NULL_IMAGE
		return

	#region STATIC TYPE-BASED FUNCTIONS
	# sort of composition based
	
	func token_init() -> void:
		subtype_name = "token"
	func token_can_be_played() -> bool:
		if GameState.game_state is GameState.Strategize:
			return true
		return false
	
	#endregion
	
class GreaseSandwich extends CardData:
	func _init() -> void:
		names = ["Grease Sandwich"]
		image_names = ["item_grease_sandwich.png"]
		effects = ["+1d6 to your HP"]
		token_init()
	func can_be_played() -> bool:
		return token_can_be_played()
	func on_play(c : Card) -> void:
		GameState.player_hp += GameState.get_dice_value(6)
		EventBus.update_flux_menu.emit()
		c.destroy_me()
     * 
     * To recap, variances contain info for their position, type, and subtype.
     */

        public static abstract class VarianceType {
        
        // Abstract method. each variance type must define how to roll events
        protected abstract EventType rollEvent();
        
        // Each concrete type defines its own event pool
        public static class Ruin extends VarianceType {
            private static final EventPool EVENTS = new EventPool()
                .add(EventType.FIND_GLIMBERSHARDS, 25.0)
                .add(EventType.DRAW_ITEM, 15.0)
                .add(EventType.ENTITY_SPAWN_HOSTILE, 20.0)
                .add(EventType.CREATE_TRAP_TOKEN, 10.0)
                .add(EventType.DAMAGE_HP, 10.0);

            @Override
            protected EventType rollEvent() {
                return EVENTS.roll();
            }
        }
        
        public static class Fringe extends VarianceType {
            private static final EventPool EVENTS = new EventPool()
                .add(EventType.DRAW_PSYCHIC, 12.0)
                .add(EventType.ENCOUNTER_NPC, 8.0)
                .add(EventType.ENTITY_SPAWN_WARPED, 15.0)
                .add(EventType.FIND_GLIMBERSHARDS, 20.0)
                .add(EventType.RESTORE_HP, 10.0);
                
            @Override
            protected EventType rollEvent() {
                return EVENTS.roll();
            }
        }

        public static class Corridor extends VarianceType {
            private static final EventPool EVENTS = new EventPool()
                .add(EventType.ENTITY_SPAWN_COMMON, 30.0)
                .add(EventType.FIND_GLIMBERSHARDS, 20.0);
                
            @Override
            protected EventType rollEvent() {
                return EVENTS.roll();
            }
        }

        public static class Chamber extends VarianceType {
            private static final EventPool EVENTS = new EventPool()
                .add(EventType.DRAW_SUMMON, 15.0)
                .add(EventType.ENTITY_SPAWN_HOSTILE, 25.0)
                .add(EventType.CREATE_FOOD_TOKEN, 10.0)
                .add(EventType.RESTORE_PP, 10.0);
                
            @Override
            protected EventType rollEvent() {
                return EVENTS.roll();
            }
        }

        public static class Fog extends VarianceType {
            private static final EventPool EVENTS = new EventPool()
                .add(EventType.DRAW_SCAN, 20.0)
                .add(EventType.ENTITY_SPAWN_WARPED, 20.0)
                .add(EventType.INFLICT_PENALTY_NAUSEOUS, 15.0);
                
            @Override
            protected EventType rollEvent() {
                return EVENTS.roll();
            }
        }

        public static class Glitch extends VarianceType {
            private static final EventPool EVENTS = new EventPool()
                .add(EventType.DISCARD_ITEM, 15.0)
                .add(EventType.DAMAGE_PP, 20.0)
                .add(EventType.DRAW_PHYSICAL, 15.0);
                
            @Override
            protected EventType rollEvent() {
                return EVENTS.roll();
            }
        }

        public static class Path extends VarianceType {
            private static final EventPool EVENTS = new EventPool()
                .add(EventType.FIND_GLIMBERSHARDS, 30.0)
                .add(EventType.REVITALIZE, 10.0)
                .add(EventType.DRAW_ITEM, 10.0);
                
            @Override
            protected EventType rollEvent() {
                return EVENTS.roll();
            }
        }
        
        // EventPool helper with weighted random selection
        protected static class EventPool {
            private List<EventEntry> entries = new ArrayList<>();
            private double totalWeight = 0;
            
            EventPool add(EventType event, double weight) {
                entries.add(new EventEntry(event, weight));
                totalWeight += weight;
                return this;
            }
            
            EventType roll() {
                double rand = Math.random() * totalWeight;
                double cumulative = 0;
                for (EventEntry entry : entries) {
                    cumulative += entry.weight;
                    if (rand <= cumulative) return entry.event;
                }
                return entries.get(entries.size() - 1).event;
            }
            
            private static class EventEntry {
                EventType event;
                double weight;
                EventEntry(EventType e, double w) { event = e; weight = w; }
            }
        }
        
        // Helper function to select a random variance type (used when initializing the array to create a random spread of variances)
        public static VarianceType getRandomVarianceType() {
            VarianceType[] types = {
                new Ruin(),
                new Fringe(),
                new Corridor(),
                new Chamber(),
                new Fog(),
                new Glitch(),
                new Path()
            };
            int index = (int) (Math.random() * types.length);
            return types[index];
        }
    }
}