<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'

const isLogin = ref(true)
const router = useRouter()
const errorMessage = ref('')

const form = ref({
  username: '',
  password: '',
  name: '',
  email: ''
})

const toggleMode = () => {
  isLogin.value = !isLogin.value
  errorMessage.value = ''
  form.value = { username: '', password: '', name: '', email: '' }
}

const handleSubmit = async () => {
  const endpoint = isLogin.value ? 'login' : 'register'
  try {
    const res = await fetch(`http://localhost:8081/api/auth/${endpoint}`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(form.value)
    })
    
    if (res.ok) {
      const user = await res.json()
      localStorage.setItem('user', JSON.stringify(user))
      router.push('/profile')
    } else {
      errorMessage.value = isLogin.value ? 'Invalid credentials' : 'Registration failed (Username might be taken)'
    }
  } catch (error) {
    errorMessage.value = 'Server unavailable'
  }
}
</script>

<template>
  <div class="card">
    <h2>{{ isLogin ? 'Twin Login' : 'Twin Register' }}</h2>
    
    <form @submit.prevent="handleSubmit">
      <div v-if="!isLogin">
        <input v-model="form.name" type="text" placeholder="Full Name" required />
        <input v-model="form.email" type="email" placeholder="Email Address" required />
      </div>
      
      <input v-model="form.username" type="text" placeholder="Username" required />
      <input v-model="form.password" type="password" placeholder="Password" required />
      
      <p v-if="errorMessage" class="error">{{ errorMessage }}</p>
      
      <button type="submit" class="primary-btn">
        {{ isLogin ? 'Sign In' : 'Sign Up' }}
      </button>
    </form>
    
    <p class="toggle-text">
      {{ isLogin ? "Don't have an account?" : "Already have an account?" }}
      <span @click="toggleMode">{{ isLogin ? 'Sign up' : 'Log in' }}</span>
    </p>
  </div>
</template>

<style scoped>
.card {
  width: 100%;
  max-width: 400px;
  padding: 2rem;
  border-radius: 1rem;
  text-align: center;
  /* Colors handled by global .card class in App.vue */
}

h2 {
  margin-bottom: 1.5rem;
  font-weight: 700;
}

.error {
  color: #ef4444;
  margin-bottom: 1rem;
  font-size: 0.875rem;
}

.toggle-text {
  margin-top: 1rem;
  font-size: 0.875rem;
  opacity: 0.8;
}

.toggle-text span {
  color: #2563eb;
  cursor: pointer;
  font-weight: 600;
}
.toggle-text span:hover {
  text-decoration: underline;
}
</style>
