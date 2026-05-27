import { useEffect } from 'react';
import './App.css';
import { loadUsers } from './loadUsers';

function App() {
  useEffect(() => {
    loadUsers();
  }, []);

  return (
    <div className="App">
      <h1>Users</h1>
      <p id="error"></p>
      <ul id="user-list"></ul>
    </div>
  );
}

export default App;
