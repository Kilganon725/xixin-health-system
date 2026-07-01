import logo from '@/assets/images/logo.png'
import yuyue from '@/assets/images/yuyue.png'
import benrenyuyue from '@/assets/images/benrenyuyue.png'
import jiashuyuyue from '@/assets/images/jiashuyuyue.png'
import hospita1 from '@/assets/images/hospita1.png'
import hospita2 from '@/assets/images/hospita2.png'
import assess1 from '@/assets/images/assess1.png'
import assess2 from '@/assets/images/assess2.png'
import assess3 from '@/assets/images/assess3.png'
import assess4 from '@/assets/images/assess4.png'
import assess5 from '@/assets/images/assess5.png'
import assess6 from '@/assets/images/assess6.png'
import doctor1 from '@/assets/images/doctor1.jpg'
import doctor2 from '@/assets/images/doctor2.jpg'
import doctor3 from '@/assets/images/doctor3.jpg'
import doctor4 from '@/assets/images/doctor4.jpg'
import doctor5 from '@/assets/images/doctor5.jpg'
import doctor6 from '@/assets/images/doctor6.jpg'
import doctor7 from '@/assets/images/doctor7.jpg'
import doctor8 from '@/assets/images/doctor8.jpg'
import info1 from '@/assets/images/info1.png'
import info2 from '@/assets/images/info2.png'
import report from '@/assets/images/report.png'
import tips from '@/assets/images/tips.png'
import user from '@/assets/images/user.png'

export const images = {
  logo,
  yuyue,
  benrenyuyue,
  jiashuyuyue,
  hospita1,
  hospita2,
  assess: [assess1, assess2, assess3, assess4, assess5, assess6],
  doctors: [doctor1, doctor2, doctor3, doctor4, doctor5, doctor6, doctor7, doctor8],
  info: [info1, info2],
  report,
  tips,
  user
}

export function getHospitalImage(hpId, picture) {
  if (picture && (picture.startsWith('data:') || picture.startsWith('http'))) {
    return picture
  }
  if (picture && picture.length > 100) {
    if (picture.startsWith('/9j/') || picture.startsWith('iVBOR')) {
      const prefix = picture.startsWith('/9j/') ? 'data:image/jpeg;base64,' : 'data:image/png;base64,'
      return prefix + picture
    }
    return picture
  }
  return Number(hpId) % 2 === 0 ? hospita2 : hospita1
}
