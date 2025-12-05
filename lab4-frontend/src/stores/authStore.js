import { defineStore } from 'pinia';
import api from '../api/axios';

export const useAuthStore = defineStore('auth', {
    state: () => ({
        user: localStorage.getItem('user') || null,
        isAuthenticated: !!localStorage.getItem('user')
    }),
    actions: {
        async login(username, password) {
            try {
                await api.post('/auth/login', { username, password });

                this.user = username;
                this.isAuthenticated = true;
                localStorage.setItem('user', username);
                return true;
            } catch (error) {
                console.error("Login failed", error);
                throw error;
            }
        },
        async register(username, password) {
            return await api.post('/auth/register', { username, password });
        },
        async logout() {
            try {
                await api.post('/auth/logout');
            } catch (e) {
                // Even if backend fails, log out on frontend
                console.error("Logout error", e);
            } finally {
                this.user = null;
                this.isAuthenticated = false;
                localStorage.removeItem('user');
            }
        }
    }
});