import React, { useState, useEffect } from 'react';
import { Student, Course, Mark, studentApi, courseApi, markApi, MarkRequest } from '../services/api';

const MarkManagement: React.FC = () => {
  const [students, setStudents] = useState<Student[]>([]);
  const [courses, setCourses] = useState<Course[]>([]);
  const [marks, setMarks] = useState<Mark[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [selectedStudent, setSelectedStudent] = useState<string>('');
  const [selectedCourse, setSelectedCourse] = useState<string>('');
  const [markValue, setMarkValue] = useState<string>('');

  useEffect(() => {
    loadData();
  }, []);

  const loadData = async () => {
    try {
      setLoading(true);
      const [studentsRes, coursesRes, marksRes] = await Promise.all([
        studentApi.getAll(),
        courseApi.getAll(),
        markApi.getAll(),
      ]);
      setStudents(studentsRes.data);
      setCourses(coursesRes.data);
      setMarks(marksRes.data);
      setError(null);
    } catch (err) {
      setError('Failed to load data');
      console.error('Error loading data:', err);
    } finally {
      setLoading(false);
    }
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!selectedStudent || !selectedCourse || !markValue) {
      setError('Please fill in all fields');
      return;
    }

    const markNum = parseFloat(markValue);
    if (isNaN(markNum) || markNum < 0 || markNum > 100) {
      setError('Mark must be a number between 0 and 100');
      return;
    }

    try {
      const markRequest: MarkRequest = {
        studentId: selectedStudent,
        courseCode: selectedCourse,
        mark: markNum,
      };
      await markApi.create(markRequest);
      await loadData();
      setSelectedStudent('');
      setSelectedCourse('');
      setMarkValue('');
      setError(null);
    } catch (err: any) {
      if (err.response?.status === 409) {
        setError('Mark already exists for this student and course');
      } else if (err.response?.status === 400) {
        setError('Invalid data provided');
      } else {
        setError('Failed to add mark');
      }
      console.error('Error adding mark:', err);
    }
  };

  const handleDelete = async (id: number) => {
    if (window.confirm('Are you sure you want to delete this mark?')) {
      try {
        await markApi.delete(id);
        await loadData();
      } catch (err) {
        setError('Failed to delete mark');
        console.error('Error deleting mark:', err);
      }
    }
  };

  if (loading) {
    return <div className="text-center py-8">Loading...</div>;
  }

  return (
    <div className="space-y-6">
      <h2 className="text-2xl font-bold text-gray-900">Mark Management</h2>

      {error && (
        <div className="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded">
          {error}
        </div>
      )}

      <div className="bg-white shadow-md rounded-lg p-6">
        <h3 className="text-lg font-medium mb-4">Add New Mark</h3>
        <form onSubmit={handleSubmit} className="space-y-4">
          <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
            <div>
              <label htmlFor="student" className="block text-sm font-medium text-gray-700">
                Student
              </label>
              <select
                id="student"
                value={selectedStudent}
                onChange={(e) => setSelectedStudent(e.target.value)}
                className="mt-1 block w-full border-gray-300 rounded-md shadow-sm focus:ring-blue-500 focus:border-blue-500"
                required
              >
                <option value="">Select Student</option>
                {students.map((student) => (
                  <option key={student.id} value={student.id}>
                    {student.id} - {student.name}
                  </option>
                ))}
              </select>
            </div>
            <div>
              <label htmlFor="course" className="block text-sm font-medium text-gray-700">
                Course
              </label>
              <select
                id="course"
                value={selectedCourse}
                onChange={(e) => setSelectedCourse(e.target.value)}
                className="mt-1 block w-full border-gray-300 rounded-md shadow-sm focus:ring-blue-500 focus:border-blue-500"
                required
              >
                <option value="">Select Course</option>
                {courses.map((course) => (
                  <option key={course.code} value={course.code}>
                    {course.code} - {course.name}
                  </option>
                ))}
              </select>
            </div>
            <div>
              <label htmlFor="mark" className="block text-sm font-medium text-gray-700">
                Mark (0-100)
              </label>
              <input
                type="number"
                id="mark"
                value={markValue}
                onChange={(e) => setMarkValue(e.target.value)}
                min="0"
                max="100"
                step="0.1"
                className="mt-1 block w-full border-gray-300 rounded-md shadow-sm focus:ring-blue-500 focus:border-blue-500"
                required
              />
            </div>
          </div>
          <button
            type="submit"
            className="bg-blue-600 text-white px-4 py-2 rounded-md hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-blue-500"
          >
            Add Mark
          </button>
        </form>
      </div>

      <div className="bg-white shadow-md rounded-lg overflow-hidden">
        <h3 className="text-lg font-medium p-6 pb-0">Existing Marks</h3>
        <table className="min-w-full divide-y divide-gray-200">
          <thead className="bg-gray-50">
            <tr>
              <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                Student
              </th>
              <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                Course
              </th>
              <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                Mark
              </th>
              <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                Actions
              </th>
            </tr>
          </thead>
          <tbody className="bg-white divide-y divide-gray-200">
            {marks.map((mark) => (
              <tr key={mark.id}>
                <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-900">
                  {mark.student.name} ({mark.student.id})
                </td>
                <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">
                  {mark.course.name} ({mark.course.code})
                </td>
                <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">
                  {mark.mark}
                </td>
                <td className="px-6 py-4 whitespace-nowrap text-sm font-medium">
                  <button
                    onClick={() => handleDelete(mark.id)}
                    className="text-red-600 hover:text-red-900"
                  >
                    Delete
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
        {marks.length === 0 && (
          <div className="text-center py-8 text-gray-500">
            No marks found. Add marks above.
          </div>
        )}
      </div>
    </div>
  );
};

export default MarkManagement;