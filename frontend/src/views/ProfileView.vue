<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()
const user = ref({})
const successMessage = ref('')
const errorMessage = ref('')

const form = ref({
  username: '',
  name: '',
  email: ''
})

onMounted(() => {
  const stored = localStorage.getItem('user')
  if (!stored) {
    router.push('/')
    return
  }
  user.value = JSON.parse(stored)
  // Prefill
  form.value = {
    username: user.value.username,
    name: user.value.name,
    email: user.value.email,
    password: ''
  }
})

const handleUpdate = async () => {
  successMessage.value = ''
  errorMessage.value = ''
  
  try {
    const res = await fetch(`http://localhost:8081/api/users/${user.value.id}`, {
      method: 'PUT',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(form.value)
    })
    
    if (res.ok) {
        const updated = await res.json()
        localStorage.setItem('user', JSON.stringify(updated))
        user.value = updated
        successMessage.value = 'Profile updated successfully!'
    } else {
        errorMessage.value = 'Failed to update profile.'
    }
  } catch (e) {
    errorMessage.value = 'Server error.'
  }
}

const logout = () => {
  localStorage.removeItem('user')
  router.push('/')
}
</script>

<template>
  <div class="card">
    <h2>My Profile</h2>
    
    <form @submit.prevent="handleUpdate">
      <div class="form-group">
        <label>Full Name</label>
        <input v-model="form.name" type="text" required />
      </div>
      
      <div class="form-group">
        <label>Email</label>
        <input v-model="form.email" type="text" required />
      </div>
      
      <div class="form-group">
        <label>Username</label>
        <input v-model="form.username" type="text" required />
      </div>

      <div class="form-group">
        <label>New Password</label>
        <input v-model="form.password" type="password" placeholder="Leave blank to keep current" />
      </div>
      
      <p v-if="successMessage" class="success">{{ successMessage }}</p>
      <p v-if="errorMessage" class="error">{{ errorMessage }}</p>
      
      <button type="submit" class="primary-btn">Save Changes</button>
    </form>
    
    <button @click="logout" class="logout-btn">Log Out</button>
  </div>
</template>

<style scoped>
.card {
  width: 100%;
  max-width: 500px;
  padding: 2rem;
  border-radius: 1rem;
  /* Colors handled by global */
}

h2 {
  margin-bottom: 2rem;
  text-align: center;
}

.form-group {
  text-align: left;
  margin-bottom: 1rem;
}

label {
  display: block;
  margin-bottom: 0.5rem;
  font-size: 0.875rem;
  font-weight: 500;
  opacity: 0.9;
}

.success {
  color: #10b981;
  text-align: center;
  margin-bottom: 1rem;
}
.error {
    color: #ef4444;
    text-align: center;
    margin-bottom: 1rem;
}

.logout-btn {
  background: none;
  border: 1px solid currentColor;
  padding: 0.5rem 1rem;
  border-radius: 8px;
  margin-top: 2rem;
  cursor: pointer;
  width: 100%;
  font-family: inherit;
  color: inherit;
  opacity: 0.6;
}
.logout-btn:hover {
    opacity: 1;
}
</style>
