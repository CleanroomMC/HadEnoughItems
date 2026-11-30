package mezz.jei.ingredients;

import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import mezz.jei.Internal;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.api.ingredients.IIngredientRegistry;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.recipe.IIngredientType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;

public class Ingredients implements IIngredients {
	private final Reference2ObjectArrayMap<IIngredientType, List<List>> inputs = new Reference2ObjectArrayMap<>();
	private final Reference2ObjectArrayMap<IIngredientType, List<List>> outputs = new Reference2ObjectArrayMap<>();

	@Override
	public <T> void setInput(IIngredientType<T> ingredientType, T input) {
		setInputs(ingredientType, Collections.singletonList(input));
	}

	@Override
	@Deprecated
	public <T> void setInput(Class<? extends T> ingredientClass, T input) {
		IngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
		IIngredientType<T> ingredientType = ingredientRegistry.getIngredientType(ingredientClass);
		setInput(ingredientType, input);
	}

	@Override
	public <T> void setInputLists(IIngredientType<T> ingredientType, List<List<T>> inputs) {
		IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
		IIngredientHelper<T> ingredientHelper = ingredientRegistry.getIngredientHelper(ingredientType);
		List<List> expandedInputs = new ArrayList<>(inputs.size());
		for (List<T> input : inputs) {
			List<T> itemStacks = ingredientHelper.expandSubtypes(input);
			expandedInputs.add(itemStacks);
		}

		this.inputs.put(ingredientType, expandedInputs);
	}

	@Override
	@Deprecated
	public <T> void setInputLists(Class<? extends T> ingredientClass, List<List<T>> inputs) {
		IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
		IIngredientType<T> ingredientType = ingredientRegistry.getIngredientType(ingredientClass);
		setInputLists(ingredientType, inputs);
	}

	@Override
	public <T> void setInputs(IIngredientType<T> ingredientType, List<T> inputs) {
		IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
		IIngredientHelper<T> ingredientHelper = ingredientRegistry.getIngredientHelper(ingredientType);
		List<List> expandedInputs = new ArrayList<>(inputs.size());
		for (T input : inputs) {
			List<T> expandedInput = ingredientHelper.expandSubtypes(Collections.singletonList(input));
			expandedInputs.add(expandedInput);
		}
		this.inputs.put(ingredientType, expandedInputs);
	}

	@Override
	@Deprecated
	public <T> void setInputs(Class<? extends T> ingredientClass, List<T> input) {
		IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
		IIngredientType<T> ingredientType = ingredientRegistry.getIngredientType(ingredientClass);
		setInputs(ingredientType, input);
	}

	@Override
	public <T> void setOutput(IIngredientType<T> ingredientType, T output) {
		setOutputs(ingredientType, Collections.singletonList(output));
	}

	@Override
	@Deprecated
	public <T> void setOutput(Class<? extends T> ingredientClass, T output) {
		IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
		IIngredientType<T> ingredientType = ingredientRegistry.getIngredientType(ingredientClass);
		setOutput(ingredientType, output);
	}

	@Override
	public <T> void setOutputs(IIngredientType<T> ingredientType, List<T> outputs) {
		IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
		IIngredientHelper<T> ingredientHelper = ingredientRegistry.getIngredientHelper(ingredientType);
		List<List> expandedOutputs = new ArrayList<>(outputs.size());
		for (T output : outputs) {
			List<T> expandedOutput = ingredientHelper.expandSubtypes(Collections.singletonList(output));
			expandedOutputs.add(expandedOutput);
		}

		this.outputs.put(ingredientType, expandedOutputs);
	}

	@Override
	@Deprecated
	public <T> void setOutputs(Class<? extends T> ingredientClass, List<T> outputs) {
		IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
		IIngredientType<T> ingredientType = ingredientRegistry.getIngredientType(ingredientClass);
		setOutputs(ingredientType, outputs);
	}

	@Override
	public <T> void setOutputLists(IIngredientType<T> ingredientType, List<List<T>> outputs) {
		IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
		IIngredientHelper<T> ingredientHelper = ingredientRegistry.getIngredientHelper(ingredientType);
		List<List> expandedOutputs = new ArrayList<>(outputs.size());
		for (List<T> output : outputs) {
			List<T> itemStacks = ingredientHelper.expandSubtypes(output);
			expandedOutputs.add(itemStacks);
		}

		this.outputs.put(ingredientType, expandedOutputs);
	}

	@Override
	@Deprecated
	public <T> void setOutputLists(Class<? extends T> ingredientClass, List<List<T>> outputs) {
		IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
		IIngredientType<T> ingredientType = ingredientRegistry.getIngredientType(ingredientClass);
		setOutputLists(ingredientType, outputs);
	}

	@Override
	public <T> List<List<T>> getInputs(IIngredientType<T> ingredientType) {
		@SuppressWarnings("unchecked")
		List<List<T>> inputs = (List<List<T>>) (Object) this.inputs.get(ingredientType);
		if (inputs == null) {
			return Collections.emptyList();
		}
		return inputs;
	}

	@Override
	@Deprecated
	public <T> List<List<T>> getInputs(Class<? extends T> ingredientClass) {
		IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
		IIngredientType<T> ingredientType = ingredientRegistry.getIngredientType(ingredientClass);
		return getInputs(ingredientType);
	}

	@Override
	public <T> List<List<T>> getOutputs(IIngredientType<T> ingredientType) {
		@SuppressWarnings("unchecked")
		List<List<T>> outputs = (List<List<T>>) (Object) this.outputs.get(ingredientType);
		if (outputs == null) {
			return Collections.emptyList();
		}
		return outputs;
	}

	@Override
	@Deprecated
	public <T> List<List<T>> getOutputs(Class<? extends T> ingredientClass) {
		IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
		IIngredientType<T> ingredientType = ingredientRegistry.getIngredientType(ingredientClass);
		return getOutputs(ingredientType);
	}

	public Map<IIngredientType, List> getInputIngredients() {
		Map<IIngredientType, List> inputIngredients = new Reference2ObjectArrayMap<>(inputs.size());
		forEachFlattened(inputs, inputIngredients::put);
		return inputIngredients;
	}

	public Map<IIngredientType, List> getOutputIngredients() {
		Map<IIngredientType, List> outputIngredients = new Reference2ObjectArrayMap<>(outputs.size());
		forEachFlattened(outputs, outputIngredients::put);
		return outputIngredients;
	}

	public Set<IIngredientType> getInputTypes() {
		return inputs.keySet();
	}

	public Set<IIngredientType> getOutputTypes() {
		return outputs.keySet();
	}

	public void forEachInputIngredient(BiConsumer<IIngredientType, List> consumer) {
		forEachFlattened(inputs, consumer);
	}

	public void forEachOutputIngredient(BiConsumer<IIngredientType, List> consumer) {
		forEachFlattened(outputs, consumer);
	}

	private static void forEachFlattened(Reference2ObjectArrayMap<IIngredientType, List<List>> ingredients, BiConsumer<IIngredientType, List> consumer) {
		ObjectIterator<Reference2ObjectMap.Entry<IIngredientType, List<List>>> entries = ingredients.reference2ObjectEntrySet().fastIterator();
		while (entries.hasNext()) {
			Reference2ObjectMap.Entry<IIngredientType, List<List>> entry = entries.next();
			List<List> slots = entry.getValue();
			int size = 0;
			for (List slot : slots) {
				size += slot.size();
			}
			List<Object> flatIngredients = new ArrayList<>(size);
			for (List slot : slots) {
				flatIngredients.addAll(slot);
			}
			consumer.accept(entry.getKey(), flatIngredients);
		}
	}
}
