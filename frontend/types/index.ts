export interface Creator {
  id: number;
  username: string;
  email: string;
  displayName: string;
  bio?: string;
  profileImageUrl?: string;
  websiteUrl?: string;
  socialLinks?: string[];
  createdAt: string;
  updatedAt: string;
  active: boolean;
}

export interface PortfolioItem {
  id: number;
  creatorId: number;
  title: string;
  description?: string;
  contentType: string;
  contentUrl: string;
  thumbnailUrl?: string;
  tags?: string[];
  viewCount: number;
  likeCount: number;
  publishedAt?: string;
  createdAt: string;
  updatedAt: string;
  published: boolean;
}

export interface AnalyticsDto {
  id: number;
  creatorId: number;
  date: string;
  totalViews: number;
  totalLikes: number;
  totalFollowers: number;
  newFollowers: number;
  viewsByContentType: Record<string, number>;
  viewsByPlatform: Record<string, number>;
  createdAt: string;
  updatedAt: string;
}

export interface CreateCreatorRequest {
  username: string;
  email: string;
  displayName: string;
  password?: string;
}

export interface CreatePortfolioItemRequest {
  creatorId: number;
  title: string;
  description?: string;
  contentType: string;
  contentUrl: string;
  thumbnailUrl?: string;
  tags?: string[];
}


