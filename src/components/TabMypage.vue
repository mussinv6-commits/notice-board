<template>
  <section id="tab-mypage" class="max-w-4xl mx-auto px-4 py-8 fade-in-up">
    <div class="bg-white p-6 rounded-3xl border border-slate-200 shadow-sm space-y-6">
      <div class="flex justify-between items-center border-b pb-4">
        <div>
          <h2 class="text-2xl font-black text-slate-900 mb-1">마이페이지</h2>
          <p class="text-xs text-slate-500">내 정보 확인 및 회원 정보 수정, 차량 등록 관리</p>
        </div>
        <div v-if="!currentUser" class="text-xs text-red-500 font-bold bg-red-50 px-3 py-1.5 rounded-lg">
          로그인이 필요합니다
        </div>
      </div>

      <div v-if="currentUser" class="grid grid-cols-1 md:grid-cols-2 gap-6 text-sm">
        <!-- 프로필 정보 영역 -->
        <div class="p-5 border rounded-2xl bg-slate-50 space-y-4 shadow-sm">
          <div class="flex justify-between items-center border-b pb-2">
            <span class="font-bold text-slate-800"><i class="fa-solid fa-user-circle mr-1.5"></i>계정 프로필</span>
            <button v-if="!isEditing" @click="startEdit" class="text-xs bg-slate-200 hover:bg-slate-300 text-slate-700 px-2 py-1 rounded transition">수정하기</button>
          </div>
          
          <div v-if="!isEditing" class="space-y-3">
            <p class="font-black text-lg text-slate-900">{{ currentUser.name }} <span class="text-xs font-normal text-slate-500 bg-slate-200 px-2 py-0.5 rounded ml-1">{{ currentUser.userType }}</span></p>
            <p class="text-slate-600 font-medium">연락처: <span class="text-slate-900">{{ currentUser.phone }}</span></p>
          </div>

          <!-- 정보 수정 폼 -->
          <form v-else @submit.prevent="updateUserInfo" class="space-y-3">
            <div>
              <label class="block text-xs font-bold text-slate-700 mb-1">이름</label>
              <input type="text" v-model="editForm.name" required class="w-full px-3 py-2 border rounded-xl focus:outline-none focus:ring-2 focus:ring-brand-main text-xs">
            </div>
            <div>
              <label class="block text-xs font-bold text-slate-700 mb-1">연락처</label>
              <input type="tel" v-model="editForm.phone" required class="w-full px-3 py-2 border rounded-xl focus:outline-none focus:ring-2 focus:ring-brand-main text-xs">
            </div>
            <div class="flex gap-2 pt-2">
              <button type="button" @click="cancelEdit" class="flex-1 bg-slate-200 hover:bg-slate-300 text-slate-700 font-bold py-2 rounded-xl text-xs transition">취소</button>
              <button type="submit" class="flex-1 bg-brand-main hover:bg-emerald-800 text-white font-bold py-2 rounded-xl text-xs transition shadow-sm">저장</button>
            </div>
          </form>
        </div>

        <!-- 차량 등록 관리 영역 -->
        <div class="p-5 border rounded-2xl bg-slate-50 space-y-4 shadow-sm">
          <div class="flex justify-between items-center border-b pb-2">
            <span class="font-bold text-slate-800"><i class="fa-solid fa-car mr-1.5"></i>등록된 차량</span>
          </div>
          
          <div v-if="currentUser.plate" class="bg-white border p-4 rounded-xl text-center shadow-sm relative group">
            <p class="text-xs text-slate-500 mb-1">현재 등록 차량 번호</p>
            <p class="text-2xl font-black text-slate-900 tracking-wider">{{ currentUser.plate }}</p>
            <button @click="deletePlate" class="absolute top-2 right-2 text-slate-400 hover:text-red-500 transition opacity-0 group-hover:opacity-100"><i class="fa-solid fa-trash-can"></i></button>
          </div>
          <div v-else class="text-center py-4">
            <p class="text-slate-500 text-sm mb-3">미등록 (차량 없이 가입)</p>
          </div>

          <!-- 차량 번호 변경/추가 폼 -->
          <form @submit.prevent="updatePlate" class="flex gap-2 pt-2 border-t border-dashed border-slate-300 mt-2">
            <input type="text" v-model="plateForm.plate" placeholder="차량번호 (예: 123가 4567)" required class="flex-1 px-3 py-2 border rounded-xl focus:outline-none focus:ring-2 focus:ring-brand-main text-xs">
            <button type="submit" class="bg-slate-800 hover:bg-slate-900 text-white font-bold px-4 py-2 rounded-xl text-xs transition shadow-sm">{{ currentUser.plate ? '변경' : '차량 등록' }}</button>
          </form>
        </div>
      </div>
      
      <!-- 로그인 안되었을 때 Placeholder -->
      <div v-else class="py-10 text-center border-2 border-dashed rounded-2xl bg-slate-50">
        <i class="fa-solid fa-lock text-4xl text-slate-300 mb-3"></i>
        <p class="text-slate-500 text-sm font-medium">로그인 후 이용할 수 있는 메뉴입니다.</p>
      </div>

    </div>
  </section>
</template>

<script setup>
import { ref, watch } from 'vue'

const props = defineProps({
  currentUser: {
    type: Object,
    default: null
  }
})

const emit = defineEmits(['update-user'])

const isEditing = ref(false)
const editForm = ref({ name: '', phone: '' })
const plateForm = ref({ plate: '' })

// props 변경 감지하여 폼 초기화
watch(() => props.currentUser, (newVal) => {
  if (newVal) {
    plateForm.value.plate = ''
  }
}, { immediate: true })

const startEdit = () => {
  editForm.value.name = props.currentUser.name
  editForm.value.phone = props.currentUser.phone
  isEditing.value = true
}

const cancelEdit = () => {
  isEditing.value = false
}

// 회원 정보 수정 (이름, 연락처)
const updateUserInfo = async () => {
  try {
    const payload = {
      ...props.currentUser,
      name: editForm.value.name,
      phone: editForm.value.phone
    }
    const res = await fetch(`http://localhost:8080/api/users/${props.currentUser.id}`, {
      method: 'PUT',
      headers: { 
        'Content-Type': 'application/json',
        'Authorization': `Bearer ${localStorage.getItem('jwtToken')}`
      },
      body: JSON.stringify(payload)
    })
    
    if (res.ok) {
      const updatedUser = await res.json()
      emit('update-user', updatedUser)
      alert('회원 정보가 성공적으로 수정되었습니다.')
      isEditing.value = false
    } else {
      alert('정보 수정에 실패했습니다.')
    }
  } catch (e) {
    alert('서버와 연결할 수 없습니다.')
  }
}

// 차량 번호 등록/수정
const updatePlate = async () => {
  try {
    const payload = {
      ...props.currentUser,
      plate: plateForm.value.plate
    }
    const res = await fetch(`http://localhost:8080/api/users/${props.currentUser.id}`, {
      method: 'PUT',
      headers: { 
        'Content-Type': 'application/json',
        'Authorization': `Bearer ${localStorage.getItem('jwtToken')}`
      },
      body: JSON.stringify(payload)
    })
    
    if (res.ok) {
      const updatedUser = await res.json()
      emit('update-user', updatedUser)
      alert('차량 번호가 등록/수정 되었습니다.')
      plateForm.value.plate = ''
    } else {
      alert('차량 번호 변경에 실패했습니다.')
    }
  } catch (e) {
    alert('서버와 연결할 수 없습니다.')
  }
}

// 차량 번호 삭제
const deletePlate = async () => {
  if (!confirm('정말로 등록된 차량 번호를 삭제하시겠습니까?')) return
  
  try {
    const payload = {
      ...props.currentUser,
      plate: null
    }
    const res = await fetch(`http://localhost:8080/api/users/${props.currentUser.id}`, {
      method: 'PUT',
      headers: { 
        'Content-Type': 'application/json',
        'Authorization': `Bearer ${localStorage.getItem('jwtToken')}`
      },
      body: JSON.stringify(payload)
    })
    
    if (res.ok) {
      const updatedUser = await res.json()
      emit('update-user', updatedUser)
      alert('차량 번호가 삭제되었습니다.')
    } else {
      alert('삭제에 실패했습니다.')
    }
  } catch (e) {
    alert('서버와 연결할 수 없습니다.')
  }
}
</script>
