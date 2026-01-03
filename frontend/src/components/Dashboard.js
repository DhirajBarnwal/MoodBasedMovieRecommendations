import React, { useState, useEffect } from 'react';
import { getAllMovies } from '../services/api';

function Dashboard() {
  const [movies, setMovies] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchMovies();
  }, []);

  const fetchMovies = async () => {
    setLoading(true);
    const data = await getAllMovies();
    setMovies(data);
    setLoading(false);
  };

  if (loading) {
    return <div style={styles.loading}>Loading movies...</div>;
  }

  return (
    <div style={styles.container}>
      <h2>All Movies ({movies.length})</h2>
      <p>Browse through our collection of movies for all moods</p>
      
      <div style={styles.grid}>
        {movies.map(movie => (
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
  container: {
    padding: '20px',
  },
  loading: {
    textAlign: 'center',
    padding: '40px',
    fontSize: '18px',
  },
  grid: {
    display: 'grid',
    gridTemplateColumns: 'repeat(auto-fill, minmax(220px, 1fr))',
    gap: '20px',
    marginTop: '20px',
  },
  card: {
    backgroundColor: 'white',
    borderRadius: '8px',
    padding: '15px',
    boxShadow: '0 2px 10px rgba(0,0,0,0.1)',
    transition: 'transform 0.2s',
    height: '100%',
    display: 'flex',
    flexDirection: 'column',
  },
  posterContainer: {
    position: 'relative',
    marginBottom: '10px',
  },
  poster: {
    width: '100%',
    height: '300px',
    objectFit: 'cover',
    borderRadius: '4px',
  },
  moodTag: {
    position: 'absolute',
    top: '10px',
    left: '10px',
    backgroundColor: 'rgba(25, 118, 210, 0.9)',
    color: 'white',
    padding: '4px 8px',
    borderRadius: '4px',
    fontSize: '12px',
    fontWeight: 'bold',
  },
  title: {
    fontSize: '16px',
    marginBottom: '8px',
    color: '#333',
    flexGrow: 1,
  },
  details: {
    fontSize: '13px',
    color: '#666',
    marginBottom: '8px',
  },
  description: {
    fontSize: '13px',
    color: '#777',
    lineHeight: '1.4',
    overflow: 'hidden',
    textOverflow: 'ellipsis',
    display: '-webkit-box',
    WebkitLineClamp: 3,
    WebkitBoxOrient: 'vertical',
  }
};

export default Dashboard;