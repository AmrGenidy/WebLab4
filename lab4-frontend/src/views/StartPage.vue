<script setup>
import { ref } from 'vue';
import { useAuthStore } from '../stores/authStore';
import { useRouter } from 'vue-router';

const auth = useAuthStore();
const router = useRouter();

const username = ref('');
const password = ref('');
const error = ref('');
const isRegistering = ref(false);

const handleSubmit = async () => {
  error.value = '';
  try {
    if (isRegistering.value) {
      await auth.register(username.value, password.value);
      alert("Registration successful! Please login.");
      isRegistering.value = false;
    } else {
      await auth.login(username.value, password.value);
      router.push('/main');
    }
  } catch (e) {
    error.value = isRegistering.value ? "Registration failed (User exists?)" : "Invalid credentials";
  }
};
</script>

<template>
  <div class="start-page">
    <header>
      <h1>Student: Amr Ibrahim Genidy Mohamed</h1>
      <p>Group: P3231 | Variant: 407888</p>
    </header>

    <div class="login-container card">
      <h2>{{ isRegistering ? 'Register' : 'Login' }}</h2>

      <form @submit.prevent="handleSubmit">
        <label>Username</label>
        <input v-model="username" type="text" required />

        <label>Password</label>
        <input v-model="password" type="password" required />

        <div v-if="error" class="error-msg">{{ error }}</div>

        <div class="actions">
          <button type="submit">{{ isRegistering ? 'Sign Up' : 'Sign In' }}</button>
          <a href="#" @click.prevent="isRegistering = !isRegistering">
            {{ isRegistering ? 'Already have an account? Login' : 'Need an account? Register' }}
          </a>
        </div>
      </form>
    </div>
  </div>
</template>

<style scoped>
.start-page {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  min-height: 100vh;
  gap: 20px;
}
.login-container {
  width: 300px;
}
.actions {
  display: flex;
  flex-direction: column;
  gap: 10px;
  margin-top: 15px;
}
.actions a {
  color: var(--secondary-color);
  text-align: center;
  font-size: 0.9em;
  text-decoration: none;
}
</style>