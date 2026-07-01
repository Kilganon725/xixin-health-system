export function formatSex(sex) {
  if (sex === 1) return '男'
  if (sex === 0) return '女'
  return '未知'
}

export function formatSetmealType(type) {
  if (type === 1) return '男士套餐'
  if (type === 0) return '女士套餐'
  return '通用套餐'
}

export function formatOrderState(state) {
  if (state === 1) return '待体检'
  if (state === 2) return '已完成'
  return '其他状态'
}

export function formatDept(deptno) {
  const map = { 1: '检验科', 2: '内科', 3: '外科' }
  return map[deptno] || '未知科室'
}

export function formatPrice(price) {
  if (price == null) return '--'
  return `¥${Number(price).toLocaleString()}`
}

export function formatDate(date) {
  if (!date) return '--'
  return String(date).slice(0, 10)
}

export function formatRange(min, max, unit, normalValue, normalValueString) {
  if (normalValueString) return normalValueString
  if (normalValue) return normalValue
  if (min != null && max != null) {
    return `${min} - ${max}${unit ? ` ${unit}` : ''}`
  }
  return '--'
}

export function sexToSetmealType(sex) {
  return sex === 1 ? 1 : 0
}

export function isAbnormal(isError) {
  return isError === 1
}

export function isNormal(isError) {
  return isError === 0
}
