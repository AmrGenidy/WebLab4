<script setup>
import { ref, computed, watch } from 'vue';

const props = defineProps(['r']);
const emit = defineEmits(['checkPoint', 'update:r', 'clearPoints']);

const xValues = [-2, -1.5, -1, -0.5, 0, 0.5, 1, 1.5, 2];
const rValues = [-2, -1.5, -1, -0.5, 0, 0.5, 1, 1.5, 2];

const x = ref(0);
const y = ref("");
const localR = ref(1);

const yError = ref("");
const rError = ref("");


watch(y, (newVal) => {
  if (newVal && newVal.includes('.')) {
    const parts = newVal.split('.');
    if (parts[1].length > 10) {
      y.value = parseFloat(newVal).toFixed(10);
      return;
    }
  }


  const val = parseFloat(newVal);
  if (newVal === "" || newVal === "-" || isNaN(val)) {
    if (newVal !== "-") yError.value = "Y must be a number";
  } else if (val < -3 || val > 5) {
    yError.value = "Y must be between -3 ... 5";
  } else {
    yError.value = "";
  }
});

const onRChange = () => {
  if (localR.value <= 0) {
    rError.value = "R must be positive (> 0)";
  } else {
    rError.value = "";
  }
  emit('update:r', localR.value);
};

const isFormValid = computed(() => {
  return yError.value === "" && rError.value === "" && y.value !== "" && y.value !== "-";
});

const onSubmit = () => {
  if (!isFormValid.value) return;

  emit('checkPoint', {
    x: x.value,
    y: parseFloat(y.value),
    r: localR.value
  });
};
</script>

<template>
  <div class="card control-panel">
    <h3>Parameters</h3>

    <!-- X Input -->
    <div class="form-group">
      <label>X Coordinate:</label>
      <div class="radio-group">
        <label v-for="val in xValues" :key="val" class="radio-label">
          <input type="radio" :value="val" v-model="x" /> {{ val }}
        </label>
      </div>
    </div>

    <!-- Y Input -->
    <div class="form-group">
      <label>Y Coordinate (-3 ... 5):</label>
      <input
          type="text"
          v-model="y"
          placeholder="Enter Y..."
          :class="{ 'input-error': yError }"
      />
      <div v-if="yError" class="error-msg">{{ yError }}</div>
    </div>

    <!-- R Input -->
    <div class="form-group">
      <label>Radius R:</label>
      <div class="radio-group">
        <label v-for="val in rValues" :key="val" class="radio-label">
          <input
              type="radio"
              :value="val"
              v-model="localR"
              @change="onRChange"
          /> {{ val }}
        </label>
      </div>
      <div v-if="rError" class="error-msg">{{ rError }}</div>
    </div>

    <div class="buttons">
      <button
          @click="onSubmit"
          :disabled="!isFormValid"
          :class="{ 'btn-disabled': !isFormValid }"
      >
        Check
      </button>

      <button @click="$emit('clearPoints')" class="clear-btn">Clear My Points</button>
    </div>
  </div>
</template>

<style scoped>
.radio-group { display: flex; flex-wrap: wrap; gap: 10px; margin-bottom: 10px; }
.radio-label { cursor: pointer; }
.error-msg { color: #ff6b6b; font-size: 0.85rem; margin-top: -5px; margin-bottom: 10px; display: block; }
.input-error { border-color: #ff6b6b !important; background-color: rgba(255, 107, 107, 0.1) !important; }
.buttons { display: flex; gap: 10px; margin-top: 15px; }
.clear-btn { background-color: #cf6679; }
button:disabled, .btn-disabled { background-color: #555 !important; color: #888 !important; cursor: not-allowed; }
</style>