import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
});

export const getAllMovies = async () => {
  try {
    const response = await api.get('/movies/all');
    return response.data;
  } catch (error) {
    console.error('Error fetching movies:', error);
    return [];
  }
};

export const getMoviesByMood = async (mood) => {
  try {
    const response = await api.get(`/movies/mood/${mood}`);
    return response.data;
  } catch (error) {
    console.error('Error fetching movies by mood:', error);
    return [];
  }
};

export const searchMovies = async (mood) => {
  try {
    const response = await api.get('/movies/search', {
      params: { mood }
    });
    return response.data;
  } catch (error) {
    console.error('Error searching movies:', error);
    return [];
  }
};

export const getAllMoods = async () => {
  try {
    const response = await api.get('/movies/moods');
    return response.data;
  } catch (error) {
    console.error('Error fetching moods:', error);
    return [];
  }
};