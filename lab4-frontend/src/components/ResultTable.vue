<script setup>
defineProps({
  points: Array,
  currentPage: Number,
  totalPages: Number
});

const emit = defineEmits(['loadPage']);
</script>

<template>
  <div class="card table-container">
    <h3>Results</h3>
    <table>
      <thead>
      <tr>
        <th>X</th>
        <th>Y</th>
        <th>R</th>
        <th>Hit</th>
        <th>User</th>
        <th>Time</th>
        <th>Process Time</th>
      </tr>
      </thead>
      <tbody>
      <tr v-for="p in points" :key="p.id">
        <td>{{ p.x.toFixed(2) }}</td>
        <td>{{ p.y.toFixed(2) }}</td>
        <td>{{ p.r }}</td>

        <td>
            <span :class="p.hit ? 'status-hit' : 'status-miss'">
              {{ p.hit ? 'Yes' : 'No' }}
            </span>
        </td>

        <td>{{ p.username }}</td>

        <td>{{ new Date(p.attemptTime).toLocaleString() }}</td>
        <td>{{ p.executionTime }} µs</td>
      </tr>
      </tbody>
    </table>

    <div class="pagination">
      <button
          :disabled="currentPage === 0"
          @click="$emit('loadPage', currentPage - 1)">
        Previous
      </button>
      <span>Page {{ currentPage + 1 }} of {{ totalPages }}</span>
      <button
          :disabled="currentPage >= totalPages - 1"
          @click="$emit('loadPage', currentPage + 1)">
        Next
      </button>
    </div>
  </div>
</template>

<style scoped>
table { width: 100%; border-collapse: collapse; color: #e0e0e0; }
th, td { border-bottom: 1px solid #444; padding: 10px; text-align: center; }
th { background-color: #333; }

.status-hit { color: #00E676; font-weight: bold; }
.status-miss { color: #FF1744; font-weight: bold; }

.pagination {
  margin-top: 15px;
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 15px;
}
</style>