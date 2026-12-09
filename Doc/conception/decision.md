# Design decisions

## Food stock key (#23)

- **Decision:** the reserve (#32) stores its quantities in an `EnumMap<FoodKind, Integer>`.
- **Key:** a new enum `FoodKind` lists the 6 kinds of food (biscuit, hot chocolate, marshmallow, oatmeal, barley sugar, candy). Each `Food` subclass returns its kind through `getKind()`.
- **Why not the classes as keys:** an `EnumMap` is simpler and faster than a `Map<Class<? extends Food>, Integer>`, and it is limited to the 6 known kinds.
- **`FoodType` is kept:** it only says whether a food is solid or liquid, so it cannot tell the kinds apart.
- **Nutritional values:** they are integers, set in `GameConfig` (`*_NUTRITION`). A real meal (oatmeal) feeds more than a sweet. Eating is capped at `MAX_STAT` (100).
