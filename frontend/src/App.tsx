import React, { useState } from 'react';
import StudentManagement from './components/StudentManagement';
import CourseManagement from './components/CourseManagement';
import MarkManagement from './components/MarkManagement';
import ResultsDisplay from './components/ResultsDisplay';

type TabType = 'students' | 'courses' | 'marks' | 'results';

function App() {
  const [activeTab, setActiveTab] = useState<TabType>('students');

  const tabs = [
    { id: 'students' as TabType, label: 'Students', component: StudentManagement },
    { id: 'courses' as TabType, label: 'Courses', component: CourseManagement },
    { id: 'marks' as TabType, label: 'Marks', component: MarkManagement },
    { id: 'results' as TabType, label: 'Results', component: ResultsDisplay },
  ];

  const ActiveComponent = tabs.find(tab => tab.id === activeTab)?.component || StudentManagement;

  return (
    <div className="min-h-screen bg-gray-100">
      <header className="bg-blue-600 text-white shadow-lg">
        <div className="container mx-auto px-4 py-6">
          <h1 className="text-3xl font-bold text-center">
            Student Result Management System
          </h1>
        </div>
      </header>

      <nav className="bg-white shadow-md">
        <div className="container mx-auto px-4">
          <div className="flex space-x-8">
            {tabs.map(tab => (
              <button
                key={tab.id}
                onClick={() => setActiveTab(tab.id)}
                className={`py-4 px-2 border-b-2 font-medium text-sm ${
                  activeTab === tab.id
                    ? 'border-blue-500 text-blue-600'
                    : 'border-transparent text-gray-500 hover:text-gray-700 hover:border-gray-300'
                }`}
              >
                {tab.label}
              </button>
            ))}
          </div>
        </div>
      </nav>

      <main className="container mx-auto px-4 py-8">
        <ActiveComponent />
      </main>
    </div>
  );
}

export default App;
