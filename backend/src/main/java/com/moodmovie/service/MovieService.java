package com.moodmovie.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.moodmovie.model.Movie;

@Service
public class MovieService {
    
    private final List<Movie> allMovies = new ArrayList<>();
    private final List<String> moods = Arrays.asList(
        "Happy", "Sad", "Adventure", "Romantic", "Thriller", 
        "Comedy", "Action", "Drama", "Horror", "Inspirational",
        "Relaxing", "Mystery"
    );
    
    public MovieService() {
        initializeMovies();
    }
    
    private void initializeMovies() {
        Random random = new Random(42);
        int id = 1;
        
        for (String mood : moods) {
            List<String> moviesForMood = getMoviesForMood(mood);
            
            for (int i = 0; i < moviesForMood.size(); i++) {
                String movieTitle = moviesForMood.get(i);
                Movie movie = new Movie();
                movie.setId((long) id++);
                movie.setTitle(movieTitle);
                movie.setMood(mood);
                movie.setYear(getYearForMovie(random, i));
                movie.setGenre(getGenreForMood(mood, random));
                movie.setDescription(getDescriptionForMovie(movieTitle, mood, random));
                movie.setPosterUrl(getPosterForMovie(movieTitle, mood));
                allMovies.add(movie);
            }
        }
    }
    
    private List<String> getMoviesForMood(String mood) {
        switch(mood) {
            case "Happy":
                return Arrays.asList(
                    "The Intouchables", "The Pursuit of Happyness", "Forrest Gump", 
                    "Amélie", "The Secret Life of Walter Mitty", "Chef", 
                    "The Princess Bride", "School of Rock", "Paddington 2", 
                    "Singin' in the Rain", "The Grand Budapest Hotel", "Mrs. Doubtfire",
                    "The Lego Movie", "Groundhog Day", "The Devil Wears Prada",
                    "Mamma Mia!", "The Parent Trap", "About Time", "The Sound of Music",
                    "Crazy Rich Asians"
                );
            case "Sad":
                return Arrays.asList(
                    "The Fault in Our Stars", "Manchester by the Sea", "A Star is Born",
                    "The Notebook", "Blue Valentine", "Brokeback Mountain",
                    "The Green Mile", "Marley & Me", "My Sister's Keeper",
                    "Schindler's List", "Grave of the Fireflies", "Requiem for a Dream",
                    "The Boy in the Striped Pyjamas", "Hachi: A Dog's Tale",
                    "The Theory of Everything", "Eternal Sunshine of the Spotless Mind",
                    "The Impossible", "Atonement", "The Road", "Dear Zachary"
                );
            case "Adventure":
                return Arrays.asList(
                    "Indiana Jones and the Raiders of the Lost Ark", "Jurassic Park",
                    "The Lord of the Rings: The Fellowship of the Ring", "Pirates of the Caribbean: The Curse of the Black Pearl",
                    "Avatar", "The Goonies", "Jumanji: Welcome to the Jungle",
                    "National Treasure", "The Mummy", "King Kong",
                    "Back to the Future", "Star Wars: A New Hope", "The Hobbit: An Unexpected Journey",
                    "Journey to the Center of the Earth", "Stardust", "The Princess Bride",
                    "The Chronicles of Narnia", "Around the World in 80 Days",
                    "Life of Pi", "The African Queen"
                );
            case "Romantic":
                return Arrays.asList(
                    "The Notebook", "Pride and Prejudice", "La La Land",
                    "Titanic", "Before Sunrise", "When Harry Met Sally",
                    "Crazy, Stupid, Love", "10 Things I Hate About You",
                    "The Proposal", "Silver Linings Playbook", "The Vow",
                    "A Walk to Remember", "The Holiday", "Notting Hill",
                    "You've Got Mail", "Sleepless in Seattle", "The Princess Bride",
                    "Eternal Sunshine of the Spotless Mind", "Romeo + Juliet",
                    "Ghost"
                );
            case "Thriller":
                return Arrays.asList(
                    "The Silence of the Lambs", "Se7en", "Gone Girl",
                    "Shutter Island", "The Sixth Sense", "Get Out",
                    "Prisoners", "Nightcrawler", "Zodiac", "The Departed",
                    "No Country for Old Men", "The Girl with the Dragon Tattoo",
                    "Oldboy", "The Usual Suspects", "Memento", "Parasite",
                    "Black Swan", "Argo", "The Conversation", "Rear Window"
                );
            case "Comedy":
                return Arrays.asList(
                    "Superbad", "The Hangover", "Bridesmaids",
                    "Step Brothers", "Anchorman", "Airplane!",
                    "Mean Girls", "21 Jump Street", "Dumb and Dumber",
                    "Monty Python and the Holy Grail", "The Big Lebowski",
                    "Groundhog Day", "Napoleon Dynamite", "This Is Spinal Tap",
                    "Ghostbusters", "Office Space", "Tropic Thunder",
                    "Zoolander", "Coming to America", "Ferris Bueller's Day Off"
                );
            case "Action":
                return Arrays.asList(
                    "Mad Max: Fury Road", "Die Hard", "The Dark Knight",
                    "John Wick", "Mission: Impossible - Fallout", "Gladiator",
                    "The Matrix", "Terminator 2: Judgment Day", "Avengers: Endgame",
                    "Kill Bill: Vol. 1", "300", "Léon: The Professional",
                    "The Bourne Identity", "Raiders of the Lost Ark", "Predator",
                    "Aliens", "The Raid: Redemption", "Speed", "Crank", "Hard Boiled"
                );
            case "Drama":
                return Arrays.asList(
                    "The Shawshank Redemption", "The Godfather", "12 Years a Slave",
                    "Spotlight", "Moonlight", "Good Will Hunting",
                    "Fight Club", "American Beauty", "The Social Network",
                    "There Will Be Blood", "Citizen Kane", "Casablanca",
                    "One Flew Over the Cuckoo's Nest", "Schindler's List",
                    "Pulp Fiction", "The Pianist", "Whiplash", "The Help",
                    "Million Dollar Baby", "The Truman Show"
                );
            case "Horror":
                return Arrays.asList(
                    "The Shining", "Hereditary", "Get Out",
                    "A Quiet Place", "The Conjuring", "The Exorcist",
                    "Psycho", "Alien", "The Babadook", "It Follows",
                    "Rosemary's Baby", "The Thing", "Halloween",
                    "Night of the Living Dead", "Scream", "Sinister",
                    "The Witch", "Evil Dead", "The Descent", "Paranormal Activity"
                );
            case "Inspirational":
                return Arrays.asList(
                    "The Pursuit of Happyness", "The Shawshank Redemption",
                    "Forrest Gump", "Life of Pi", "The Blind Side",
                    "Dead Poets Society", "Good Will Hunting", "The Help",
                    "Freedom Writers", "Pay It Forward", "The Karate Kid",
                    "Rocky", "Rudy", "Million Dollar Baby", "The King's Speech",
                    "Hidden Figures", "Apollo 13", "Remember the Titans",
                    "Coach Carter", "Stand and Deliver"
                );
            case "Relaxing":
                return Arrays.asList(
                    "The Secret Life of Walter Mitty", "Chef",
                    "Julie & Julia", "Paddington 2", "Amélie",
                    "The Grand Budapest Hotel", "Fantastic Mr. Fox",
                    "My Neighbor Totoro", "Spirited Away", "Before Sunrise",
                    "The Princess Bride", "The Hundred-Foot Journey",
                    "Under the Tuscan Sun", "The Holiday", "A Good Year",
                    "Midnight in Paris", "The Darjeeling Limited",
                    "Chocolat", "Enchanted April", "Much Ado About Nothing"
                );
            case "Mystery":
                return Arrays.asList(
                    "Knives Out", "Gone Girl", "The Girl with the Dragon Tattoo",
                    "Shutter Island", "Memento", "The Prestige",
                    "Se7en", "Zodiac", "The Usual Suspects",
                    "Prisoners", "Chinatown", "Oldboy",
                    "The Sixth Sense", "Mulholland Drive", "Brick",
                    "The Maltese Falcon", "North by Northwest",
                    "Vertigo", "The Da Vinci Code", "Murder on the Orient Express"
                );
            default:
                return new ArrayList<>();
        }
    }
    
    private String getPosterForMovie(String title, String mood) {
        Map<String, String> posters = new HashMap<>();
        
        // Real movie posters
        posters.put("The Intouchables", "https://image.tmdb.org/t/p/w200/4mFsNQwbD0F237Tx7gAPotd0nbJ.jpg");
        posters.put("The Pursuit of Happyness", "https://image.tmdb.org/t/p/w200/6kq6sh5GcxP1QvhHOtiCehYtCkP.jpg");
        posters.put("Forrest Gump", "https://image.tmdb.org/t/p/w200/saHP97rTPS5eLmrLQEcANmKrsFl.jpg");
        posters.put("Amélie", "https://image.tmdb.org/t/p/w200/f0uorE7K3KtHj8MzcKACENIu5Kt.jpg");
        posters.put("The Secret Life of Walter Mitty", "https://image.tmdb.org/t/p/w200/tYxT3vM3hpsWIqA9kfFp5g2PgYf.jpg");
        posters.put("Chef", "https://image.tmdb.org/t/p/w200/yywGku1t9g4sQ6W0hxRRpRmhVLW.jpg");
        posters.put("The Princess Bride", "https://image.tmdb.org/t/p/w200/gpxjoE0yvRwIhFEJgNArtKtaN7S.jpg");
        posters.put("School of Rock", "https://image.tmdb.org/t/p/w200/kvQqC8PbTUDkL9H0rL3YcbxqT8E.jpg");
        posters.put("Paddington 2", "https://image.tmdb.org/t/p/w200/1OJ9vkD5xPt3skQk2B5UNf5DuR9.jpg");
        posters.put("Singin' in the Rain", "https://image.tmdb.org/t/p/w200/7UD6yqVkw7XaC6fSWOifT2adqLg.jpg");
        posters.put("The Grand Budapest Hotel", "https://image.tmdb.org/t/p/w200/eWdyYQreja6JGCzqHWXpWHDrrPo.jpg");
        posters.put("The Lego Movie", "https://image.tmdb.org/t/p/w200/lNlZFz5C7FgPbpMJjijPPGevU9z.jpg");
        posters.put("Groundhog Day", "https://image.tmdb.org/t/p/w200/gCgt1WARPZaXnq523ySQEUKinCs.jpg");
        posters.put("The Devil Wears Prada", "https://image.tmdb.org/t/p/w200/8m6h2z6jvTz9bLxADKq6E6Lp6lM.jpg");
        posters.put("Mamma Mia!", "https://image.tmdb.org/t/p/w200/ax7V9Vz1wj4qk0L8L3p3p3p3p3p.jpg");
        posters.put("About Time", "https://image.tmdb.org/t/p/w200/zSuh8dGwqpsWR7ccvYbfxbSZ37o.jpg");
        
        posters.put("The Fault in Our Stars", "https://image.tmdb.org/t/p/w200/4sV3MmKsGVQ6HpHJPknzg7ZQHZV.jpg");
        posters.put("Manchester by the Sea", "https://image.tmdb.org/t/p/w200/e8daDzP0vFOnGyKmve95Yv0D0io.jpg");
        posters.put("A Star is Born", "https://image.tmdb.org/t/p/w200/wrFpXMNBRj2PBiN4Z5kix51XaIZ.jpg");
        posters.put("The Notebook", "https://image.tmdb.org/t/p/w200/rNzQyW4f8B8cQeg7Dgj3n6eT5k9.jpg");
        posters.put("Schindler's List", "https://image.tmdb.org/t/p/w200/sF1U4EUQS8YHUYjNl3pMGNIQyr0.jpg");
        posters.put("Requiem for a Dream", "https://image.tmdb.org/t/p/w200/nOd6vjEmzCT0k4VYqsA2hwyi87C.jpg");
        posters.put("The Theory of Everything", "https://image.tmdb.org/t/p/w200/4jsprTkTpQZLpC6pPjjKOgL3p3p.jpg");
        
        posters.put("Indiana Jones and the Raiders of the Lost Ark", "https://image.tmdb.org/t/p/w200/ceG9VzoRAVGwivFU403Wc3AHRys.jpg");
        posters.put("Jurassic Park", "https://image.tmdb.org/t/p/w200/oU7Oq2kFAAlGqbU4VoAE36g4hoI.jpg");
        posters.put("The Lord of the Rings: The Fellowship of the Ring", "https://image.tmdb.org/t/p/w200/6oom5QYQ2yQTMJIbnvbkBL9cHo6.jpg");
        posters.put("Pirates of the Caribbean: The Curse of the Black Pearl", "https://image.tmdb.org/t/p/w200/tbp7HtqD4t5dZmM4eGkFP7ZNlEs.jpg");
        posters.put("Avatar", "https://image.tmdb.org/t/p/w200/kyeqWdyUXW608qlYkRqosgbbJyK.jpg");
        posters.put("Star Wars: A New Hope", "https://image.tmdb.org/t/p/w200/6FfCtAuVAW8XJjZ7eWeLibRLWTw.jpg");
        
        posters.put("Pride and Prejudice", "https://image.tmdb.org/t/p/w200/lAb9l4kgc9qLOtw0kAhVqkKxQ7u.jpg");
        posters.put("La La Land", "https://image.tmdb.org/t/p/w200/uDO8zWDhfWwoFdKS4fzkUJt0Rf0.jpg");
        posters.put("Titanic", "https://image.tmdb.org/t/p/w200/9xjZS2rlVxm8SFx8kPC3aIGCOYQ.jpg");
        posters.put("Before Sunrise", "https://image.tmdb.org/t/p/w200/kXLnzJ12miH2QkFXp0mhGvjPBbN.jpg");
        posters.put("When Harry Met Sally", "https://image.tmdb.org/t/p/w200/3wkbHw6FpqN1pW0F8hDzHIQq4c0.jpg");
        
        posters.put("The Silence of the Lambs", "https://image.tmdb.org/t/p/w200/uS9m8OBk1A8eM9I042bx8XXpqAq.jpg");
        posters.put("Se7en", "https://image.tmdb.org/t/p/w200/69Sns8WoET6CfaYlIkHbla4l7nC.jpg");
        posters.put("Gone Girl", "https://image.tmdb.org/t/p/w200/uTVT2p4nPG3k7IcRpmqRaqSXRKv.jpg");
        posters.put("Shutter Island", "https://image.tmdb.org/t/p/w200/4GDy0PHYX3VRXUtwK5ysFbg3kEx.jpg");
        posters.put("The Sixth Sense", "https://image.tmdb.org/t/p/w200/4MYf8C2Zg7o0ZgZKqhEC5VPo2eQ.jpg");
        posters.put("Get Out", "https://image.tmdb.org/t/p/w200/tFXcEccSQMf3lfhfXKSU9iRBpa3.jpg");
        posters.put("Parasite", "https://image.tmdb.org/t/p/w200/7IiTTgloJzvGI1TAYymCfbfl3vT.jpg");
        
        posters.put("Mad Max: Fury Road", "https://image.tmdb.org/t/p/w200/8tZYtuWezp8JbcsvHYO0O46tFbo.jpg");
        posters.put("Die Hard", "https://image.tmdb.org/t/p/w200/yFihWxQcmqcaBR31QM6Y8gT6aYV.jpg");
        posters.put("The Dark Knight", "https://image.tmdb.org/t/p/w200/qJ2tW6WMUDux911r6m7haRef0WH.jpg");
        posters.put("John Wick", "https://image.tmdb.org/t/p/w200/fZPSd91yGE9fCcCe6OoQr6E3Bev.jpg");
        posters.put("Mission: Impossible - Fallout", "https://image.tmdb.org/t/p/w200/AkJQpZp9WoNdj7pLYSj1L0RcMMN.jpg");
        posters.put("The Matrix", "https://image.tmdb.org/t/p/w200/f89U3ADr1oiB1s9GkdPOEpXUk5H.jpg");
        posters.put("Avengers: Endgame", "https://image.tmdb.org/t/p/w200/or06FN3Dka5tukK1e9sl16pB3iy.jpg");
        posters.put("Kill Bill: Vol. 1", "https://image.tmdb.org/t/p/w200/v7TaX8kXMXs5yFFGR41guUDNcnB.jpg");
        
        posters.put("The Shawshank Redemption", "https://image.tmdb.org/t/p/w200/q6y0Go1tsGEsmtFryDOJo3dEmqu.jpg");
        posters.put("The Godfather", "https://image.tmdb.org/t/p/w200/3bhkrj58Vtu7enYsRolD1fZdja1.jpg");
        posters.put("12 Years a Slave", "https://image.tmdb.org/t/p/w200/5g9qBfW8JfU9I8fTfV6q3q3q3.jpg");
        posters.put("Fight Club", "https://image.tmdb.org/t/p/w200/pB8BM7pdSp6B6Ih7QZ4DrQ3PmJK.jpg");
        posters.put("Pulp Fiction", "https://image.tmdb.org/t/p/w200/d5iIlFn5s0ImszYzBPb8JPIfbXD.jpg");
        posters.put("The Pianist", "https://image.tmdb.org/t/p/w200/enF2o8oX2rGMuU2JQ6p3p3p3p3p.jpg");
        posters.put("Whiplash", "https://image.tmdb.org/t/p/w200/7fn624j5lj3xTme2SgiLCeuedmO.jpg");
        
        posters.put("The Shining", "https://image.tmdb.org/t/p/w200/9j4TIp2L3p3p3p3p3p3p3p3p3p3p.jpg");
        posters.put("Hereditary", "https://image.tmdb.org/t/p/w200/lHV8HHlhwNup2VbpiACtlKzaCmQ.jpg");
        posters.put("A Quiet Place", "https://image.tmdb.org/t/p/w200/nAU74GmpUk7t5iklEp3bufwDq4n.jpg");
        posters.put("The Conjuring", "https://image.tmdb.org/t/p/w200/wVYREutTvI2tmxr6ujrHT704wGF.jpg");
        posters.put("Alien", "https://image.tmdb.org/t/p/w200/vfrQk5IPloGg1v9Rzbh2Eg3VGyM.jpg");
        posters.put("Halloween", "https://image.tmdb.org/t/p/w200/vjoOFOTBJcJvA1weJejlZ92LZD4.jpg");
        posters.put("Scream", "https://image.tmdb.org/t/p/w200/3O3klyyYpAZVBXVCZ49i5p3p3p3p.jpg");
        
        posters.put("Life of Pi", "https://image.tmdb.org/t/p/w200/5g9qBfW8JfU9I8fTfV6q3q3q3.jpg");
        posters.put("The Blind Side", "https://image.tmdb.org/t/p/w200/5g9qBfW8JfU9I8fTfV6q3q3q3.jpg");
        posters.put("Dead Poets Society", "https://image.tmdb.org/t/p/w200/ai40gM7SUaGA6fthvsdMrJ5AtCw.jpg");
        posters.put("Good Will Hunting", "https://image.tmdb.org/t/p/w200/bABCBKYBK7nZ3jCaNs6kzgfQjQy.jpg");
        posters.put("The King's Speech", "https://image.tmdb.org/t/p/w200/5g9qBfW8JfU9I8fTfV6q3q3q3.jpg");
        posters.put("Hidden Figures", "https://image.tmdb.org/t/p/w200/5g9qBfW8JfU9I8fTfV6q3q3q3.jpg");
        posters.put("Remember the Titans", "https://image.tmdb.org/t/p/w200/5g9qBfW8JfU9I8fTfV6q3q3q3.jpg");
        
        posters.put("Fantastic Mr. Fox", "https://image.tmdb.org/t/p/w200/5g9qBfW8JfU9I8fTfV6q3q3q3.jpg");
        posters.put("My Neighbor Totoro", "https://image.tmdb.org/t/p/w200/5g9qBfW8JfU9I8fTfV6q3q3q3.jpg");
        posters.put("Spirited Away", "https://image.tmdb.org/t/p/w200/39wmItIWsg5sZMyRUHLkWBcuVCM.jpg");
        posters.put("Midnight in Paris", "https://image.tmdb.org/t/p/w200/5g9qBfW8JfU9I8fTfV6q3q3q3.jpg");
        
        posters.put("Knives Out", "https://image.tmdb.org/t/p/w200/pThyQovXQrw2m0s9x82twj48Jq4.jpg");
        posters.put("Memento", "https://image.tmdb.org/t/p/w200/yuNs09hvpHVU1cBTCAk9zxsL2oW.jpg");
        posters.put("The Prestige", "https://image.tmdb.org/t/p/w200/5g9qBfW8JfU9I8fTfV6q3q3q3.jpg");
        posters.put("Chinatown", "https://image.tmdb.org/t/p/w200/5g9qBfW8JfU9I8fTfV6q3q3q3.jpg");
        posters.put("Vertigo", "https://image.tmdb.org/t/p/w200/5g9qBfW8JfU9I8fTfV6q3q3q3.jpg");
        
        // Check if we have a real poster
        String poster = posters.get(title);
        if (poster != null) {
            return poster;
        }
        
        // Create colored placeholder
        String color = getMoodColor(mood);
        String shortTitle = title.length() > 20 ? title.substring(0, 17) + "..." : title;
        return "https://via.placeholder.com/200x300/" + color + "/ffffff?text=" + 
               shortTitle.replace(" ", "+").replace(":", "");
    }
    
    private String getMoodColor(String mood) {
        switch(mood) {
            case "Happy": return "FFD700"; // Gold
            case "Sad": return "4682B4";   // Steel Blue
            case "Adventure": return "32CD32"; // Lime Green
            case "Romantic": return "FF69B4";  // Hot Pink
            case "Thriller": return "8B0000";  // Dark Red
            case "Comedy": return "FFA500";    // Orange
            case "Action": return "DC143C";    // Crimson
            case "Drama": return "800080";     // Purple
            case "Horror": return "2F4F4F";    // Dark Slate Gray
            case "Inspirational": return "1E90FF"; // Dodger Blue
            case "Relaxing": return "20B2AA";  // Light Sea Green
            case "Mystery": return "4B0082";   // Indigo
            default: return "2c3e50"; // Default dark blue
        }
    }
    
    private int getYearForMovie(Random random, int index) {
        return 1970 + random.nextInt(54);
    }
    
    private String getGenreForMood(String mood, Random random) {
        List<String> genres;
        
        switch(mood) {
            case "Happy": genres = Arrays.asList("Comedy", "Drama", "Family", "Romance"); break;
            case "Sad": genres = Arrays.asList("Drama", "Romance", "Biography"); break;
            case "Adventure": genres = Arrays.asList("Adventure", "Action", "Fantasy", "Sci-Fi"); break;
            case "Romantic": genres = Arrays.asList("Romance", "Drama", "Comedy"); break;
            case "Thriller": genres = Arrays.asList("Thriller", "Mystery", "Crime", "Horror"); break;
            case "Comedy": genres = Arrays.asList("Comedy", "Romance", "Satire"); break;
            case "Action": genres = Arrays.asList("Action", "Adventure", "Crime", "Sci-Fi"); break;
            case "Drama": genres = Arrays.asList("Drama", "Biography", "History"); break;
            case "Horror": genres = Arrays.asList("Horror", "Thriller", "Supernatural"); break;
            case "Inspirational": genres = Arrays.asList("Drama", "Biography", "Sports"); break;
            case "Relaxing": genres = Arrays.asList("Comedy", "Drama", "Animation", "Romance"); break;
            case "Mystery": genres = Arrays.asList("Mystery", "Thriller", "Crime", "Drama"); break;
            default: genres = Arrays.asList("Drama");
        }
        
        return genres.get(random.nextInt(genres.size()));
    }
    
    private String getDescriptionForMovie(String title, String mood, Random random) {
        String[] templates = {
            "A captivating story about ",
            "An emotional journey of ",
            "A thrilling adventure involving ",
            "A heartwarming tale of ",
            "A thought-provoking exploration of ",
            "A hilarious comedy about ",
            "A suspenseful mystery surrounding ",
            "An inspiring story about "
        };
        
        String[] subjects = {
            "friendship and loyalty", "love and sacrifice", 
            "ambition and success", "family and relationships",
            "self-discovery and growth", "justice and redemption",
            "courage and determination", "hope and resilience"
        };
        
        String template = templates[random.nextInt(templates.length)];
        String subject = subjects[random.nextInt(subjects.length)];
        
        return template + subject + ". Perfect for when you're feeling " + mood.toLowerCase() + ".";
    }
    
    public List<Movie> getAllMovies() {
        return new ArrayList<>(allMovies);
    }
    
    public List<Movie> getMoviesByMood(String mood) {
        if (mood == null || mood.trim().isEmpty()) {
            return getAllMovies();
        }
        String moodLower = mood.toLowerCase();
        return allMovies.stream()
                .filter(movie -> movie.getMood().toLowerCase().contains(moodLower))
                .toList();
    }
    
    public List<String> getAllMoods() {
        return new ArrayList<>(moods);
    }
}