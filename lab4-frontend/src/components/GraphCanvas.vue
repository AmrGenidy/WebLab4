<script setup>
import { computed } from 'vue';

const props = defineProps({
  r: { type: Number, required: true },
  points: { type: Array, default: () => [] }
});

const emit = defineEmits(['graphClick']);

const SVG_SIZE = 300;
const CENTER = 150;
const VISUAL_R = 100;


const displayR = computed(() => props.r > 0 ? props.r : 1);


const getCx = (x) => CENTER + (x / displayR.value) * VISUAL_R;
const getCy = (y) => CENTER - (y / displayR.value) * VISUAL_R;

const handleClick = (event) => {
  if (props.r <= 0) {
    alert("Please select a positive Radius R first.");
    return;
  }

  const svg = event.target.closest('svg');
  const rect = svg.getBoundingClientRect();
  const clickX = event.clientX - rect.left;
  const clickY = event.clientY - rect.top;

  const mathX = ((clickX - CENTER) / VISUAL_R) * props.r;
  const mathY = -((clickY - CENTER) / VISUAL_R) * props.r;


  emit('graphClick', {
    x: mathX.toFixed(2),
    y: mathY.toFixed(2),
    r: props.r
  });
};

</script>

<template>
  <div class="card graph-container">
    <svg :width="SVG_SIZE" :height="SVG_SIZE" @click="handleClick" class="graph-svg">


      <!-- 1. Top-Right: Quarter Circle (R) -->
      <path d="M 150 150 L 250 150 A 100 100 0 0 0 150 50 Z" class="area" />

      <!-- 2. Top-Left: Triangle (x=-R/2, y=R/2) -->
      <polygon points="150,150 100,150 150,100" class="area" />

      <!-- 3. Bottom-Left: Rectangle (x=-R, y=-R/2) -->
      <rect x="50" y="150" width="100" height="50" class="area" />

      <!-- === AXIS & GRID === -->
      <line x1="0" y1="150" x2="300" y2="150" stroke="#aaa" stroke-width="2" />
      <line x1="150" y1="0" x2="150" y2="300" stroke="#aaa" stroke-width="2" />
      <!-- Arrows -->
      <polygon points="300,150 295,145 295,155" fill="#aaa" />
      <polygon points="150,0 145,5 155,5" fill="#aaa" />

      <!-- === DYNAMIC LABELS (Change based on R) === -->

      <!-- X Axis Labels -->
      <line x1="250" y1="147" x2="250" y2="153" stroke="white" />
      <text x="245" y="140" class="lbl">{{ displayR }}</text>

      <line x1="200" y1="147" x2="200" y2="153" stroke="white" />
      <text x="190" y="140" class="lbl">{{ displayR/2 }}</text>

      <line x1="100" y1="147" x2="100" y2="153" stroke="white" />
      <text x="90" y="140" class="lbl">{{ -displayR/2 }}</text>

      <line x1="50" y1="147" x2="50" y2="153" stroke="white" />
      <text x="45" y="140" class="lbl">{{ -displayR }}</text>

      <!-- Y Axis Labels -->
      <line x1="147" y1="50" x2="153" y2="50" stroke="white" />
      <text x="160" y="55" class="lbl">{{ displayR }}</text>

      <line x1="147" y1="100" x2="153" y2="100" stroke="white" />
      <text x="160" y="105" class="lbl">{{ displayR/2 }}</text>

      <line x1="147" y1="200" x2="153" y2="200" stroke="white" />
      <text x="160" y="205" class="lbl">{{ -displayR/2 }}</text>

      <line x1="147" y1="250" x2="153" y2="250" stroke="white" />
      <text x="160" y="255" class="lbl">{{ -displayR }}</text>

      <text x="290" y="140" fill="white" font-weight="bold">X</text>
      <text x="160" y="15" fill="white" font-weight="bold">Y</text>

      <circle
          v-for="p in points"
          :key="p.id"
          :cx="getCx(p.x)"
          :cy="getCy(p.y)"
          r="4"
          :class="p.hit ? 'hit' : 'miss'"
          stroke="black"
          stroke-width="1"
      />
    </svg>
  </div>
</template>

<style scoped>
.graph-container {
  display: flex;
  justify-content: center;
  align-items: center;
  background-color: #2c2c2c;
  padding: 10px;
  border-radius: 4px;
}
.graph-svg {
  background-color: #1e1e1e;
  cursor: crosshair;
  border: 1px solid #444;
}
.area {
  fill: rgba(187, 134, 252, 0.5);
  stroke: #bb86fc;
  stroke-width: 1;
}
.lbl {
  font-size: 12px;
  fill: #e0e0e0;
  font-family: monospace;
}
.hit { fill: #00E676; }
.miss { fill: #FF1744; }
</style>