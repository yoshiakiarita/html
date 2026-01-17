<template>
  <div>
    <h1>ユーザー検索</h1>
    <input v-model="inputUser" placeholder="ユーザー名:" />
    <button @click="fetchUsers">検索</button>

    <p v-if="users && users.result">検索結果: {{ users.result }}</p>
    <p v-if="users && users.id">ID: {{ users.id }}</p>
    <p v-if="users && users.username">ユーザー名: {{ users.username }}</p>
    <p v-if="users && users.age">年齢: {{ users.age }}</p>

  </div>
</template>

<script>
import axios from 'axios';

export default {
 data() {
   return {
     inputUser: '',
     users: null
   };
 },
 mounted() {
   this.fetchUsers();
 },
 methods: {
   async fetchUsers() {
     try {
       const response = await axios.get('http://localhost:8080/vue', {
         params: { user: this.inputUser }
       });
       this.users = response.data;
     } catch (error) {
       console.error("Error fetching users:", error);
       this.users = null;
     }
   }
 }
};
</script>

