package com.example.demo.infrastructure.config;

import com.example.demo.domain.model.Analytics;
import com.example.demo.domain.model.Creator;
import com.example.demo.domain.model.PortfolioItem;
import com.example.demo.domain.repository.AnalyticsRepository;
import com.example.demo.domain.repository.CreatorRepository;
import com.example.demo.domain.repository.PortfolioItemRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * Data Initializer for seeding dummy data
 * Only runs in development profile to avoid seeding production data
 */
@Configuration
public class DataInitializer {
	private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);
	private static final Random random = new Random(42); // Fixed seed for consistent data

	@Bean
	@Profile("!prod") // Only run if not in production profile
	public CommandLineRunner initData(
		CreatorRepository creatorRepository,
		PortfolioItemRepository portfolioItemRepository,
		AnalyticsRepository analyticsRepository
	) {
		return args -> {
			// Check if data already exists
			if (!creatorRepository.findAll().isEmpty()) {
				logger.info("Database already contains data. Skipping data initialization.");
				return;
			}

			logger.info("Initializing dummy data...");

			List<Creator> dummyCreators = Arrays.asList(
				createCreator(
					"techguru",
					"techguru@example.com",
					"Tech Guru",
					"Passionate about technology, coding tutorials, and software development. Sharing knowledge one video at a time!",
					"https://techguru.dev",
					Arrays.asList("https://youtube.com/@techguru", "https://twitter.com/techguru")
				),
				createCreator(
					"artistic_soul",
					"artistic@example.com",
					"Artistic Soul",
					"Digital artist creating stunning visuals and sharing my creative process. Let's make art together!",
					"https://artisticsoul.com",
					Arrays.asList("https://instagram.com/artistic_soul", "https://tiktok.com/@artistic_soul")
				),
				createCreator(
					"fitness_coach",
					"fitness@example.com",
					"Fitness Coach Mike",
					"Certified fitness trainer helping you achieve your health goals. Workout routines, nutrition tips, and motivation!",
					"https://fitnesscoachmike.com",
					Arrays.asList("https://youtube.com/@fitnesscoachmike", "https://instagram.com/fitnesscoachmike")
				),
				createCreator(
					"foodie_adventures",
					"foodie@example.com",
					"Foodie Adventures",
					"Exploring the world one dish at a time! Restaurant reviews, recipes, and culinary adventures.",
					"https://foodieadventures.com",
					Arrays.asList("https://instagram.com/foodie_adventures", "https://youtube.com/@foodieadventures")
				),
				createCreator(
					"travel_vlogger",
					"travel@example.com",
					"Wanderlust Travel",
					"Documenting my journey around the world. Travel tips, hidden gems, and unforgettable experiences!",
					"https://wanderlusttravel.com",
					Arrays.asList("https://youtube.com/@wanderlusttravel", "https://instagram.com/wanderlusttravel")
				),
				createCreator(
					"music_producer",
					"music@example.com",
					"DJ SoundWave",
					"Electronic music producer and DJ. New tracks every week, live sets, and behind-the-scenes content!",
					"https://djsoundwave.com",
					Arrays.asList("https://soundcloud.com/djsoundwave", "https://spotify.com/artist/djsoundwave")
				),
				createCreator(
					"gaming_pro",
					"gaming@example.com",
					"Pro Gamer",
					"Competitive gaming, game reviews, and live streams. Join me for epic gaming sessions!",
					"https://progamer.com",
					Arrays.asList("https://twitch.tv/progamer", "https://youtube.com/@progamer")
				),
				createCreator(
					"bookworm",
					"books@example.com",
					"The Bookworm",
					"Book reviews, reading recommendations, and literary discussions. Let's talk about books!",
					"https://thebookworm.com",
					Arrays.asList("https://instagram.com/thebookworm", "https://goodreads.com/thebookworm")
				)
			);

			// Save all creators and create portfolio items + analytics
			for (Creator creator : dummyCreators) {
				Creator savedCreator = creatorRepository.save(creator);
				logger.debug("Created creator: {}", creator.getUsername());

				// Create portfolio items for this creator
				createPortfolioItems(savedCreator.getId(), creator.getUsername(), portfolioItemRepository);

				// Create analytics data for the past 30 days
				createAnalyticsData(savedCreator.getId(), creator.getUsername(), analyticsRepository);
			}

			logger.info("Successfully initialized {} dummy creators with portfolio items and analytics", dummyCreators.size());
		};
	}

	private Creator createCreator(
		String username,
		String email,
		String displayName,
		String bio,
		String websiteUrl,
		List<String> socialLinks
	) {
		Creator creator = new Creator(username, email, displayName);
		creator.setBio(bio);
		creator.setWebsiteUrl(websiteUrl);
		if (socialLinks != null) {
			creator.setSocialLinks(socialLinks);
		}
		return creator;
	}

	private void createPortfolioItems(Long creatorId, String username, PortfolioItemRepository portfolioItemRepository) {
		// Different portfolio items based on creator type
		List<PortfolioItem> items = switch (username) {
			case "techguru" ->
				Arrays.asList(
					createPortfolioItem(creatorId, "Getting Started with React Hooks", "VIDEO",
						"Learn the fundamentals of React Hooks in this comprehensive tutorial.",
						"https://example.com/videos/react-hooks", "https://via.placeholder.com/300",
						Arrays.asList("react", "javascript", "tutorial"), 1250, 89),
					createPortfolioItem(creatorId, "Building REST APIs with Spring Boot", "VIDEO",
						"A step-by-step guide to creating RESTful APIs using Spring Boot.",
						"https://example.com/videos/spring-boot-api", "https://via.placeholder.com/300",
						Arrays.asList("java", "spring", "backend"), 980, 67),
					createPortfolioItem(creatorId, "TypeScript Best Practices", "ARTICLE",
						"Essential TypeScript patterns and practices every developer should know.",
						"https://example.com/articles/typescript-best-practices", "https://via.placeholder.com/300",
						Arrays.asList("typescript", "programming", "best-practices"), 750, 45)
				);
			case "artistic_soul" ->
				Arrays.asList(
					createPortfolioItem(creatorId, "Digital Portrait Series", "IMAGE",
						"A collection of stunning digital portraits showcasing modern art techniques.",
						"https://example.com/images/portrait-series", "https://via.placeholder.com/300",
						Arrays.asList("digital-art", "portrait", "illustration"), 2100, 156),
					createPortfolioItem(creatorId, "Time-lapse: Creating a Fantasy Landscape", "VIDEO",
						"Watch the creation process of a fantasy landscape from start to finish.",
						"https://example.com/videos/fantasy-landscape", "https://via.placeholder.com/300",
						Arrays.asList("digital-art", "tutorial", "landscape"), 1890, 134)
				);
			case "fitness_coach" ->
				Arrays.asList(
					createPortfolioItem(creatorId, "30-Minute Full Body Workout", "VIDEO",
						"An intense full-body workout you can do at home with no equipment.",
						"https://example.com/videos/full-body-workout", "https://via.placeholder.com/300",
						Arrays.asList("fitness", "workout", "home-exercise"), 3200, 245),
					createPortfolioItem(creatorId, "Meal Prep Sunday Guide", "ARTICLE",
						"Complete guide to meal prepping for the week ahead.",
						"https://example.com/articles/meal-prep-guide", "https://via.placeholder.com/300",
						Arrays.asList("nutrition", "meal-prep", "health"), 1450, 98)
				);
			case "foodie_adventures" ->
				Arrays.asList(
					createPortfolioItem(creatorId, "Best Pizza in NYC", "VIDEO",
						"Trying the top 5 pizza places in New York City.",
						"https://example.com/videos/nyc-pizza", "https://via.placeholder.com/300",
						Arrays.asList("food", "pizza", "nyc", "review"), 4500, 312),
					createPortfolioItem(creatorId, "Homemade Pasta Recipe", "VIDEO",
						"Learn to make authentic Italian pasta from scratch.",
						"https://example.com/videos/pasta-recipe", "https://via.placeholder.com/300",
						Arrays.asList("cooking", "pasta", "recipe"), 2800, 201)
				);
			case "travel_vlogger" ->
				Arrays.asList(
					createPortfolioItem(creatorId, "24 Hours in Tokyo", "VIDEO",
						"Exploring the vibrant streets of Tokyo in just one day.",
						"https://example.com/videos/tokyo-24h", "https://via.placeholder.com/300",
						Arrays.asList("travel", "tokyo", "japan", "vlog"), 5600, 423),
					createPortfolioItem(creatorId, "Hidden Gems of Bali", "VIDEO",
						"Discovering the secret spots that most tourists miss.",
						"https://example.com/videos/bali-hidden-gems", "https://via.placeholder.com/300",
						Arrays.asList("travel", "bali", "adventure"), 3800, 267)
				);
			case "music_producer" ->
				Arrays.asList(
					createPortfolioItem(creatorId, "Midnight Dreams - New Track", "PODCAST",
						"Latest electronic track with deep bass and atmospheric synths.",
						"https://example.com/audio/midnight-dreams", "https://via.placeholder.com/300",
						Arrays.asList("electronic", "music", "new-release"), 8900, 567),
					createPortfolioItem(creatorId, "Studio Session: Making of 'Neon Nights'", "VIDEO",
						"Behind the scenes of creating my latest hit track.",
						"https://example.com/videos/studio-session", "https://via.placeholder.com/300",
						Arrays.asList("music-production", "behind-the-scenes"), 2100, 145)
				);
			case "gaming_pro" ->
				Arrays.asList(
					createPortfolioItem(creatorId, "Epic 1v5 Clutch - Competitive Match", "VIDEO",
						"Incredible clutch play in a ranked competitive match.",
						"https://example.com/videos/epic-clutch", "https://via.placeholder.com/300",
						Arrays.asList("gaming", "competitive", "highlights"), 12000, 890),
					createPortfolioItem(creatorId, "Game Review: Latest RPG Release", "VIDEO",
						"Detailed review of the newest RPG with gameplay and analysis.",
						"https://example.com/videos/rpg-review", "https://via.placeholder.com/300",
						Arrays.asList("gaming", "review", "rpg"), 6700, 445)
				);
			default -> // bookworm
				Arrays.asList(
					createPortfolioItem(creatorId, "Top 10 Books of 2024", "ARTICLE",
						"My favorite reads from this year with detailed reviews.",
						"https://example.com/articles/top-books-2024", "https://via.placeholder.com/300",
						Arrays.asList("books", "reading", "review"), 2100, 178),
					createPortfolioItem(creatorId, "Book Club Discussion: Sci-Fi Classics", "PODCAST",
						"Deep dive into classic science fiction literature.",
						"https://example.com/podcasts/sci-fi-discussion", "https://via.placeholder.com/300",
						Arrays.asList("books", "podcast", "sci-fi"), 1450, 112)
				);
		};

		for (PortfolioItem item : items) {
			portfolioItemRepository.save(item);
		}
	}

	private PortfolioItem createPortfolioItem(
		Long creatorId, String title, String contentType, String description,
		String contentUrl, String thumbnailUrl, List<String> tags,
		int viewCount, int likeCount
	) {
		PortfolioItem item = new PortfolioItem(creatorId, title, contentType);
		item.setDescription(description);
		item.setContentUrl(contentUrl);
		item.setThumbnailUrl(thumbnailUrl);
		item.setViewCount(viewCount);
		item.setLikeCount(likeCount);
		item.setPublished(true);
		item.setPublishedAt(LocalDateTime.now().minusDays(random.nextInt(30)));
		if (tags != null) {
			tags.forEach(item::addTag);
		}
		return item;
	}

	private void createAnalyticsData(Long creatorId, String username, AnalyticsRepository analyticsRepository) {
		LocalDate today = LocalDate.now();
		int baseFollowers = 1000 + random.nextInt(5000);
		int totalFollowers = baseFollowers;

		// Create analytics for the past 30 days
		for (int i = 29; i >= 0; i--) {
			LocalDate date = today.minusDays(i);
			Analytics analytics = new Analytics(creatorId, date);

			// Generate realistic daily metrics with some variation
			int dailyViews = 50 + random.nextInt(500);
			int dailyLikes = (int) (dailyViews * (0.05 + random.nextDouble() * 0.15)); // 5-20% like rate
			int newFollowers = random.nextInt(20) - 5; // -5 to 15 new followers per day
			if (newFollowers < 0) newFollowers = 0;
			totalFollowers += newFollowers;

			analytics.setTotalViews(dailyViews);
			analytics.setTotalLikes(dailyLikes);
			analytics.setTotalFollowers(totalFollowers);
			analytics.setNewFollowers(newFollowers);

			// Set views by content type (varies by creator)
			Map<String, Integer> viewsByContentType = new HashMap<>();
			switch (username) {
				case "techguru" -> { // mostly VIDEO, some ARTICLE
					viewsByContentType.put("VIDEO", (int) (dailyViews * 0.7));
					viewsByContentType.put("ARTICLE", (int) (dailyViews * 0.3));
				}
				case "artistic_soul" -> { // IMAGE and VIDEO
					viewsByContentType.put("IMAGE", (int) (dailyViews * 0.6));
					viewsByContentType.put("VIDEO", (int) (dailyViews * 0.4));
				}
				case "fitness_coach", "foodie_adventures", "travel_vlogger" -> // mostly VIDEO
					viewsByContentType.put("VIDEO", dailyViews);
				case "music_producer" -> { // PODCAST and VIDEO
					viewsByContentType.put("PODCAST", (int) (dailyViews * 0.7));
					viewsByContentType.put("VIDEO", (int) (dailyViews * 0.3));
				}
				case "gaming_pro" -> // VIDEO
					viewsByContentType.put("VIDEO", dailyViews);
				default -> { // bookworm - ARTICLE and PODCAST
					viewsByContentType.put("ARTICLE", (int) (dailyViews * 0.6));
					viewsByContentType.put("PODCAST", (int) (dailyViews * 0.4));
				}
			}
			analytics.setViewsByContentType(viewsByContentType);

			// Set views by platform
			Map<String, Integer> viewsByPlatform = new HashMap<>();
			viewsByPlatform.put("YouTube", (int) (dailyViews * 0.4));
			viewsByPlatform.put("Instagram", (int) (dailyViews * 0.3));
			viewsByPlatform.put("TikTok", (int) (dailyViews * 0.2));
			viewsByPlatform.put("Twitter", (int) (dailyViews * 0.1));
			analytics.setViewsByPlatform(viewsByPlatform);

			analyticsRepository.save(analytics);
		}
	}
}

