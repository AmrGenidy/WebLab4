<script setup>
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { useAuthStore } from '../stores/authStore';
import api from '../api/axios';

import ControlPanel from '../components/ControlPanel.vue';
import GraphCanvas from '../components/GraphCanvas.vue';
import ResultTable from '../components/ResultTable.vue';

const auth = useAuthStore();
const router = useRouter();

const r = ref(1);
const points = ref([]);
const currentPage = ref(0);
const totalPages = ref(0);

// Fetch data (1 Million Points pagination)
const fetchPoints = async (page = 0) => {
  try {
    const res = await api.get(`/points?page=${page}&size=10`);
    points.value = res.data.content;
    currentPage.value = res.data.pageable.pageNumber;
    totalPages.value = res.data.totalPages;
  } catch (e) {
    if(e.response && e.response.status === 403) router.push('/');
  }
};

const handleAddPoint = async (pointData) => {
  const payload = {
    x: pointData.x,
    y: pointData.y,
    r: pointData.r || r.value
  };

  try {
    await api.post('/points', payload);
    fetchPoints(currentPage.value); // Refresh table
  } catch (e) {
    if (e.response && e.response.data) {
      console.error("Server Error:", e.response.data);
      alert("Error: " + JSON.stringify(e.response.data));
    } else {
      alert("Error adding point");
    }
  }
};

const handleClear = async () => {
  if(confirm("Delete all your points?")) {
    await api.delete('/points');
    fetchPoints(0);
  }
};

const logout = () => {
  auth.logout();
  router.push('/');
};

onMounted(() => {
  fetchPoints(0);
});
</script>

<template>
  <div class="app-container main-layout">
    <header>
      <h1>Point Checker</h1>
      <div class="user-info">
        Logged in as: <strong>{{ auth.user }}</strong>
        <button @click="logout" class="logout-btn">Logout</button>
      </div>
    </header>

    <div class="graph-area">
      <GraphCanvas :r="r" :points="points" @graphClick="handleAddPoint" />
    </div>

    <div class="control-area">
      <ControlPanel
          v-model:r="r"
          @checkPoint="handleAddPoint"
          @clearPoints="handleClear"
      />
    </div>

    <div class="table-area">
      <ResultTable
          :points="points"
          :currentPage="currentPage"
          :totalPages="totalPages"
          @loadPage="fetchPoints"
      />
    </div>
  </div>
</template>

<style scoped>
.logout-btn {
  margin-left: 15px;
  background-color: transparent;
  border: 1px solid var(--error-color);
  color: var(--error-color);
  padding: 5px 10px;
}

.main-layout {
  display: grid;
  /* Mobile First (Default) */
  grid-template-columns: 1fr;
  grid-template-areas:
    "header"
    "graph"
    "controls"
    "table";
}

header { grid-area: header; }
.graph-area { grid-area: graph; }
.control-area { grid-area: controls; }
.table-area { grid-area: table; }

/* Tablet (669px - 1053px) */
@media (min-width: 669px) {
  .main-layout {
    grid-template-columns: 1fr 1fr;
    grid-template-areas:
      "header header"
      "graph controls"
      "table table";
  }
}

/* Desktop (>= 1054px) */
@media (min-width: 1054px) {
  .main-layout {
    grid-template-columns: 350px 1fr;
    grid-template-areas:
      "header header"
      "graph table"
      "controls table";
  }
}
</style>