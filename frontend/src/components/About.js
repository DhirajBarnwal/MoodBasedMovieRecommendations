import React from 'react';

function About() {
  return (
    <div style={styles.container}>
      <div style={styles.content}>
        <h2>About Mood Movie Recommendations</h2>
        
        <div style={styles.section}>
          <h3>🎯 Our Mission</h3>
          <p>
            We help you find the perfect movie based on your current mood. 
            Whether you're feeling happy, sad, adventurous, or romantic, 
            we have curated recommendations just for you.
          </p>
        </div>
        
        <div style={styles.section}>
          <h3>🎬 How It Works</h3>
          <ul style={styles.list}>
            <li>Browse all movies in the Dashboard</li>
            <li>Search movies by entering your mood in the search bar</li>
            <li>Get personalized movie recommendations</li>
            <li>Discover new movies across 12 different moods</li>
          </ul>
        </div>
        
        <div style={styles.section}>
          <h3>🌈 Available Moods</h3>
          <div style={styles.moodsGrid}>
            {['Happy', 'Sad', 'Adventure', 'Romantic', 'Thriller', 'Comedy', 
              'Action', 'Drama', 'Horror', 'Inspirational', 'Relaxing', 'Mystery']
              .map((mood, index) => (
                <span key={index} style={styles.moodPill}>
                  {mood}
                </span>
              ))}
          </div>
        </div>
        
        <div style={styles.section}>
          <h3>📊 Our Collection</h3>
          <p>
            We have 240 movies in our database - 20 movies for each of the 12 moods. 
            Each movie is carefully categorized to match your emotional state.
          </p>
        </div>
      </div>
    </div>
  );
}

const styles = {
  container: {
    padding: '20px',
    maxWidth: '800px',
    margin: '0 auto',
  },
  content: {
    backgroundColor: 'white',
    padding: '30px',
    borderRadius: '8px',
    boxShadow: '0 2px 10px rgba(0,0,0,0.1)',
  },
  section: {
    marginBottom: '30px',
  },
  list: {
    paddingLeft: '20px',
    lineHeight: '1.8',
  },
  moodsGrid: {
    display: 'flex',
    flexWrap: 'wrap',
    gap: '10px',
    marginTop: '10px',
  },
  moodPill: {
    backgroundColor: '#e3f2fd',
    color: '#1976d2',
    padding: '6px 12px',
    borderRadius: '20px',
    fontSize: '14px',
  }
};

export default About;