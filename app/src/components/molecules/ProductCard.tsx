import React from 'react';
import { Product } from '../../types/Product';
import { Card } from '../atoms/Card';
import { Button } from '../atoms/Button';

interface ProductCardProps {
  product: Product;
  onAffiliateClick: (product: Product) => void;
}

export const ProductCard: React.FC<ProductCardProps> = ({ product, onAffiliateClick }) => {
  const formatPrice = (price: number) => {
    return new Intl.NumberFormat('en-US', {
      style: 'currency',
      currency: 'USD',
    }).format(price);
  };

  const formatCommission = (commission: number) => {
    return `${(commission * 100).toFixed(1)}%`;
  };

  return (
    <Card className="overflow-hidden hover:shadow-lg transition-shadow duration-200">
      <img
        src={product.imageUrl}
        alt={product.name}
        className="w-full h-48 object-cover"
        onError={(e) => {
          e.currentTarget.src = '/placeholder-image.jpg';
        }}
      />
      <div className="p-4">
        <h3 className="text-lg font-semibold text-gray-800 mb-2">{product.name}</h3>
        <p className="text-gray-600 text-sm mb-3 line-clamp-2">{product.description}</p>
        <div className="flex justify-between items-center mb-3">
          <span className="text-xl font-bold text-green-600">{formatPrice(product.price)}</span>
          <span className="text-sm text-blue-600 bg-blue-100 px-2 py-1 rounded">
            {formatCommission(product.commission)} commission
          </span>
        </div>
        <Button
          onClick={() => onAffiliateClick(product)}
          className="w-full"
        >
          Become Affiliate
        </Button>
      </div>
    </Card>
  );
};
