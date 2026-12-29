package vectorwing.farmersdelight.common.extension;

public interface FoodDataExtension
{
	default void fd$addForcedExhaustion(float forcedExhaustion) {
		throw new AssertionError("Implemented via mixin, you should not be seeing this.");
	}

	default void fd$setForcedExhaustion(float forcedExhaustion) {
		throw new AssertionError("Implemented via mixin, you should not be seeing this.");
	}

	default float fd$getForcedExhaustionLevel() {
		throw new AssertionError("Implemented via mixin, you should not be seeing this.");
	}
}
