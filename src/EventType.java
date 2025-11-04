//This file exists to define EventType constants
public class EventType {
    // Item/Card related
    public static final EventType DRAW_ITEM = new EventType("DRAW_ITEM");
    public static final EventType DRAW_PHYSICAL = new EventType("DRAW_PHYSICAL");
    public static final EventType DRAW_PSYCHIC = new EventType("DRAW_PSYCHIC");
    public static final EventType DRAW_SUMMON = new EventType("DRAW_SUMMON");
    public static final EventType DRAW_SCAN = new EventType("DRAW_SCAN");
    
    // Resource related
    public static final EventType FIND_GLIMBERSHARDS = new EventType("FIND_GLIMBERSHARDS");
    public static final EventType LOSE_GLIMBERSHARDS = new EventType("LOSE_GLIMBERSHARDS");
    public static final EventType CREATE_FOOD_TOKEN = new EventType("CREATE_FOOD_TOKEN");
    public static final EventType CREATE_ICHOR_TOKEN = new EventType("CREATE_ICHOR_TOKEN");
    public static final EventType CREATE_TRAP_TOKEN = new EventType("CREATE_TRAP_TOKEN");
    public static final EventType CREATE_STEALTH_TOKEN = new EventType("CREATE_STEALTH_TOKEN");
    
    // Entity spawns
    public static final EventType ENTITY_SPAWN_ANY = new EventType("ENTITY_SPAWN_ANY");
    public static final EventType ENTITY_SPAWN_COMMON = new EventType("ENTITY_SPAWN_COMMON");
    public static final EventType ENTITY_SPAWN_WARPED = new EventType("ENTITY_SPAWN_WARPED");
    public static final EventType ENTITY_SPAWN_HOSTILE = new EventType("ENTITY_SPAWN_HOSTILE");
    
    // Restoration
    public static final EventType RESTORE_HP = new EventType("RESTORE_HP");
    public static final EventType RESTORE_PP = new EventType("RESTORE_PP");
    public static final EventType INCREASE_XP = new EventType("INCREASE_XP");
    
    // Damage
    public static final EventType DAMAGE_HP = new EventType("DAMAGE_HP");
    public static final EventType DAMAGE_PP = new EventType("DAMAGE_PP");
    public static final EventType DIMINISH_XP = new EventType("DIMINISH_XP");
    
    // Discards
    public static final EventType DISCARD_ITEM = new EventType("DISCARD_ITEM");
    public static final EventType DISCARD_PHYSICAL = new EventType("DISCARD_PHYSICAL");
    public static final EventType DISCARD_PSYCHIC = new EventType("DISCARD_PSYCHIC");
    public static final EventType DISCARD_SUMMON = new EventType("DISCARD_SUMMON");
    public static final EventType DISCARD_SCAN = new EventType("DISCARD_SCAN");
    
    // Penalties
    public static final EventType INFLICT_PENALTY_WOUNDED = new EventType("INFLICT_PENALTY_WOUNDED");
    public static final EventType INFLICT_PENALTY_SHATTERED = new EventType("INFLICT_PENALTY_SHATTERED");
    public static final EventType INFLICT_PENALTY_LOST = new EventType("INFLICT_PENALTY_LOST");
    public static final EventType INFLICT_PENALTY_CLUNTED = new EventType("INFLICT_PENALTY_CLUNTED");
    public static final EventType INFLICT_PENALTY_NAUSEOUS = new EventType("INFLICT_PENALTY_NAUSEOUS");
    public static final EventType INFLICT_PENALTY_THREEBLED = new EventType("INFLICT_PENALTY_THREEBLED");
    public static final EventType INFLICT_PENALTY_DECAY = new EventType("INFLICT_PENALTY_DECAY");
    
    // Encounters
    public static final EventType ENCOUNTER_NPC = new EventType("ENCOUNTER_NPC");
    
    // Special
    public static final EventType DELOCATE = new EventType("DELOCATE");
    public static final EventType NULL_ALL = new EventType("NULL_ALL");
    public static final EventType REVITALIZE = new EventType("REVITALIZE");
    
    private final String name;
    
    private EventType(String name) {
        this.name = name;
    }
    
    @Override
    public String toString() {
        return name;
    }
}
