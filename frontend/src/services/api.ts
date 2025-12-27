import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

export interface Student {
  id: string;
  name: string;
  marks?: Mark[];
}

export interface Course {
  code: string;
  name: string;
  marks?: Mark[];
}

export interface Mark {
  id: number;
  student: Student;
  course: Course;
  mark: number;
}

export interface MarkRequest {
  studentId: string;
  courseCode: string;
  mark: number;
}

export interface StudentResult {
  id: string;
  name: string;
  total: number;
  average: number;
  grade: string;
  marks: { [courseCode: string]: number };
}

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Students API
export const studentApi = {
  getAll: () => api.get<Student[]>('/students'),
  getById: (id: string) => api.get<Student>(`/students/${id}`),
  create: (student: Omit<Student, 'marks'>) => api.post<Student>('/students', student),
  update: (id: string, student: Omit<Student, 'marks'>) => api.put<Student>(`/students/${id}`, student),
  delete: (id: string) => api.delete(`/students/${id}`),
};

// Courses API
export const courseApi = {
  getAll: () => api.get<Course[]>('/courses'),
  getByCode: (code: string) => api.get<Course>(`/courses/${code}`),
  create: (course: Course) => api.post<Course>('/courses', course),
  update: (code: string, course: Course) => api.put<Course>(`/courses/${code}`, course),
  delete: (code: string) => api.delete(`/courses/${code}`),
};

// Marks API
export const markApi = {
  getAll: () => api.get<Mark[]>('/marks'),
  getByStudent: (studentId: string) => api.get<Mark[]>(`/marks/student/${studentId}`),
  getByCourse: (courseCode: string) => api.get<Mark[]>(`/marks/course/${courseCode}`),
  create: (mark: MarkRequest) => api.post<Mark>('/marks', mark),
  update: (id: number, mark: MarkRequest) => api.put<Mark>(`/marks/${id}`, mark),
  delete: (id: number) => api.delete(`/marks/${id}`),
};

// Utility function to calculate student results
export const calculateStudentResult = (student: Student): StudentResult => {
  const marks = student.marks || [];
  const markMap: { [courseCode: string]: number } = {};
  let total = 0;

  marks.forEach(mark => {
    markMap[mark.course.code] = mark.mark;
    total += mark.mark;
  });

  const average = marks.length > 0 ? total / marks.length : 0;
  const grade = calculateGrade(average);

  return {
    id: student.id,
    name: student.name,
    total,
    average,
    grade,
    marks: markMap,
  };
};

const calculateGrade = (average: number): string => {
  if (average >= 90) return 'A';
  else if (average >= 80) return 'B';
  else if (average >= 70) return 'C';
  else if (average >= 60) return 'D';
  else return 'F';
};

export default api;