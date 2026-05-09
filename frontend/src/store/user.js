import { defineStore } from 'pinia'
import { getToken, setToken, removeToken, getUser, setUser, removeUser } from '../utils/auth'

export const useUserStore = defineStore('user', {
  state: () => ({
    token: getToken() || '',
    user: getUser() || null
  }),

  getters: {
    isLoggedIn: (state) => !!state.token,
    role: (state) => state.user?.role || '',
    username: (state) => state.user?.username || ''
  },

  actions: {
    login(data) {
      const { token, user } = data
      setToken(token)
      setUser(user)
      this.$patch({
        token,
        user: { ...user }
      })
    },

    logout() {
      removeToken()
      removeUser()
      this.$patch({
        token: '',
        user: null
      })
    },

    updateUser(user) {
      const newUser = { ...user }
      setUser(newUser)
      this.$patch({ user: newUser })
    }
  }
})
