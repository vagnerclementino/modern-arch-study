import axios from 'axios';
import { Product, AffiliateRequest } from '../types/Product';

const api = axios.create({
  baseURL: '/api/v1',
  timeout: 10000,
});

// Mock mode for development
const USE_MOCK = process.env.NODE_ENV === 'development';

export const productService = {
  async getAllProducts(): Promise<Product[]> {
    if (USE_MOCK) {
      // Use local JSON file for testing
      const response = await fetch('/mock-products.json');
      return response.json();
    }
    
    const response = await api.get<Product[]>('/products');
    return response.data;
  },

  async getProductById(id: string): Promise<Product> {
    if (USE_MOCK) {
      const products = await this.getAllProducts();
      const product = products.find(p => p.id === id);
      if (!product) {
        throw new Error('Product not found');
      }
      return product;
    }
    
    const response = await api.get<Product>(`/products/${id}`);
    return response.data;
  },

  async registerAffiliate(productId: string, request: AffiliateRequest): Promise<string> {
    if (USE_MOCK) {
      // Mock response for testing
      return `Affiliate ${request.name} registered successfully for product: ${productId}`;
    }
    
    const response = await api.post<string>(`/products/${productId}/affiliate`, request);
    return response.data;
  },
};
