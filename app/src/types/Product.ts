export interface Product {
  id: string;
  name: string;
  description: string;
  price: number;
  commission: number;
  imageUrl: string;
  dateCreated: string;
  lastUpdated: string;
}

export interface AffiliateRequest {
  email: string;
  name: string;
}
