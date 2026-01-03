import React, { useState } from 'react';

function Navbar({ onSearch, activeTab, setActiveTab }) {
  const [searchTerm, setSearchTerm] = useState('');

  const handleSearch = (e) => {
    e.preventDefault();
    if (searchTerm.trim()) {
      onSearch(searchTerm);
      setActiveTab('search');
    }
  };

  const handleKeyPress = (e) => {
    if (e.key === 'Enter') {
      handleSearch(e);
    }
  };

  return (
    <nav style={styles.navbar}>
      <div style={styles.logo}>🎬 MoodMovies</div>
      
      <div style={styles.navLinks}>
        <button 
          style={activeTab === 'dashboard' ? styles.activeButton : styles.button}
          onClick={() => setActiveTab('dashboard')}
        >
          Dashboard
        </button>
        <button 
          style={activeTab === 'about' ? styles.activeButton : styles.button}
          onClick={() => setActiveTab('about')}
        >
          About
        </button>
      </div>
      
      <div style={styles.searchContainer}>
        <input
          type="text"
          placeholder="Enter mood (e.g., Happy, Sad, Adventure...)"
          value={searchTerm}
          onChange={(e) => setSearchTerm(e.target.value)}
          onKeyPress={handleKeyPress}
          style={styles.searchInput}
        />
        <button 
          onClick={handleSearch}
          style={styles.searchButton}
        >
          Search
        </button>
      </div>
    </nav>
  );
}

const styles = {
  navbar: {
    display: 'flex',
    justifyContent: 'space-between',
    alignItems: 'center',
    padding: '15px 30px',
    backgroundColor: '#2c3e50',
    color: 'white',
  },
  logo: {
    fontSize: '24px',
    fontWeight: 'bold',
  },
  navLinks: {
    display: 'flex',
    gap: '15px',
  },
  button: {
    padding: '8px 16px',
    backgroundColor: 'transparent',
    border: '1px solid white',
    color: 'white',
    borderRadius: '4px',
    cursor: 'pointer',
  },
  activeButton: {
    padding: '8px 16px',
    backgroundColor: '#007bff',
    border: 'none',
    color: 'white',
    borderRadius: '4px',
    cursor: 'pointer',
  },
  searchContainer: {
    display: 'flex',
    gap: '10px',
  },
  searchInput: {
    padding: '8px 12px',
    width: '250px',
    borderRadius: '4px',
    border: 'none',
  },
  searchButton: {
    padding: '8px 16px',
    backgroundColor: '#007bff',
    border: 'none',
    color: 'white',
    borderRadius: '4px',
    cursor: 'pointer',
  }
};

export default Navbar;