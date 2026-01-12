<script setup>
import { ref, onMounted } from 'vue'
import { RouterView } from 'vue-router'

const isDarkMode = ref(true)

const toggleTheme = () => {
  isDarkMode.value = !isDarkMode.value
  updateTheme()
}

const updateTheme = () => {
    document.body.className = isDarkMode.value ? 'dark-mode' : 'light-mode'
}

onMounted(() => {
    updateTheme()
})
</script>

<template>
  <div class="app-container">
    <button class="theme-toggle" @click="toggleTheme">
      {{ isDarkMode ? 'Light Mode' : 'Dark Mode' }}
    </button>
    <RouterView />
  </div>
</template>

<style>
@import url('https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap');

* {
  box-sizing: border-box;
  margin: 0;
  padding: 0;
}

body {
  font-family: 'Inter', sans-serif;
  transition: background-color 0.3s ease, color 0.3s ease;
  min-height: 100vh;
}

/* Dark Mode (Default) */
body.dark-mode {
  background-color: #111827;
  color: #f9fafb;
}
body.dark-mode .card {
  background-color: #1f2937;
  border: 1px solid #374151; /* Optional for definition */
}
body.dark-mode input {
  background-color: #374151;
  border: 1px solid #4b5563;
  color: #f9fafb;
}

/* Light Mode */
body.light-mode {
  background-color: #f3f4f6;
  color: #1f2937;
}
body.light-mode .card {
  background-color: #ffffff;
  box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.1);
  border: none;
}
body.light-mode input {
  background-color: #ffffff;
  border: 1px solid #d1d5db; /* Default light border usually */ 
  color: #1f2937;
}

/* Shared Elements */
button.primary-btn {
  background-color: #2563eb;
  color: white;
  border: none;
  padding: 0.75rem 1rem;
  border-radius: 8px;
  width: 100%;
  cursor: pointer;
  font-size: 1rem;
  font-weight: 500;
  transition: background-color 0.2s;
}

button.primary-btn:hover {
  background-color: #1d4ed8;
}

input {
  padding: 0.75rem 1rem;
  border-radius: 8px;
  width: 100%;
  margin-bottom: 1rem;
  font-family: inherit;
  font-size: 1rem;
  outline: none;
}
</style>

<style scoped>
.app-container {
  min-height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  position: relative;
}

.theme-toggle {
  position: absolute;
  top: 20px;
  right: 20px;
  background: none;
  border: 1px solid currentColor;
  padding: 5px 10px;
  border-radius: 5px;
  cursor: pointer;
  font-family: inherit;
  color: inherit;
  opacity: 0.8;
}
.theme-toggle:hover {
  opacity: 1;
}
</style>
