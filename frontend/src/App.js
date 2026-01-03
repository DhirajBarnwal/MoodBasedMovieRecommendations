import React, { useState, useEffect } from 'react';
import Navbar from './components/Navbar';
import Dashboard from './components/Dashboard';
import About from './components/About';
import { searchMovies, getAllMoods } from './services/api';
import './index.css';

function App() {
  const [activeTab, setActiveTab] = useState('dashboard');
  const [searchResults, setSearchResults] = useState([]);
  const [isSearching, setIsSearching] = useState(false);
  const [availableMoods, setAvailableMoods] = useState([]);

  useEffect(() => {
    fetchMoods();
  }, []);

  const fetchMoods = async () => {
    const moods = await getAllMoods();
    setAvailableMoods(moods);
  };

  const handleSearch = async (mood) => {
    if (!mood.trim()) return;
    
    setIsSearching(true);
    const results = await searchMovies(mood);
    setSearchResults(results);
    setIsSearching(false);
  };

  return (
    <div className="App">
      <Navbar 
        onSearch={handleSearch} 
        activeTab={activeTab}
        setActiveTab={setActiveTab}
      />
      
      <div style={styles.content}>
        {activeTab === 'dashboard' && (
          <>
            {isSearching ? (
              <div style={styles.loading}>Searching movies...</div>
            ) : searchResults.length > 0 ? (
              <SearchResults results={searchResults} />
            ) : (
              <Dashboard />
            )}
          </>
        )}
        
        {activeTab === 'about' && <About />}
        
        {activeTab === 'search' && searchResults.length === 0 && !isSearching && (
          <div style={styles.noResults}>
            <h3>No movies found for your search</h3>
            <p>Try one of these moods: {availableMoods.join(', ')}</p>
          </div>
        )}
      </div>
    </div>
  );
}

function SearchResults({ results }) {
  return (
    <div style={styles.searchResults}>
      <h2>Search Results ({results.length} movies found)</h2>
      <div style={styles.grid}>
        {results.map(movie => (
          <div key={movie.id} style={styles.card}>
            <div style={styles.posterContainer}>
              <img 
                src={movie.posterUrl} 
                alt={movie.title}
                style={styles.poster}
                onError={(e) => {
                  e.target.onerror = null;
                  e.target.src = 'https://via.placeholder.com/200x300/cccccc/666666?text=No+Poster';
                }}
              />
              <div style={styles.moodTag}>{movie.mood}</div>
            </div>
            <h3 style={styles.title}>{movie.title}</h3>
            <p style={styles.details}>
              <strong>Year:</strong> {movie.year} | 
              <strong> Genre:</strong> {movie.genre}
            </p>
            <p style={styles.description}>{movie.description}</p>
          </div>
        ))}
      </div>
    </div>
  );
}
const styles = {
  content: {
    padding: '20px',
  },
  loading: {
    textAlign: 'center',
    padding: '40px',
    fontSize: '18px',
  },
  noResults: {
    textAlign: 'center',
    padding: '40px',
    backgroundColor: 'white',
    borderRadius: '8px',
    marginTop: '20px',
  },
  searchResults: {
    padding: '20px',
  },
  grid: {
    display: 'grid',
    gridTemplateColumns: 'repeat(auto-fill, minmax(280px, 1fr))',
    gap: '20px',
    marginTop: '20px',
  },
  card: {
    backgroundColor: 'white',
    borderRadius: '8px',
    padding: '20px',
    boxShadow: '0 2px 10px rgba(0,0,0,0.1)',
    transition: 'transform 0.2s',
  },
  moodTag: {
    display: 'inline-block',
    backgroundColor: '#e3f2fd',
    color: '#1976d2',
    padding: '4px 8px',
    borderRadius: '4px',
    fontSize: '12px',
    fontWeight: 'bold',
    marginBottom: '10px',
  },
  title: {
    fontSize: '18px',
    marginBottom: '10px',
    color: '#333',
  },
  details: {
    fontSize: '14px',
    color: '#666',
    marginBottom: '10px',
  },
  description: {
    fontSize: '14px',
    color: '#777',
    lineHeight: '1.5',
  }
};

export default App;