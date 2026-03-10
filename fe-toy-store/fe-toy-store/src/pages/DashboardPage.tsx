import React from 'react';
import {
  Package,
  ShoppingBag,
  TrendingUp,
  Users,
  Plus,
  Edit,
  Trash2,
  Eye,
  Search,
} from 'lucide-react';
import { Button } from '../components/common/Button';
import { Badge } from '../components/common/Badge';
import { Sidebar } from '../components/layout/Sidebar';

const stats = [
  { label: 'Total Products', value: '248', change: '+12', icon: Package, color: 'bg-blue-50 text-blue-600' },
  { label: 'Orders Today', value: '34', change: '+8', icon: ShoppingBag, color: 'bg-green-50 text-green-600' },
  { label: 'Revenue', value: '$12,450', change: '+23%', icon: TrendingUp, color: 'bg-rose-50 text-rose-600' },
  { label: 'Total Customers', value: '1,892', change: '+5%', icon: Users, color: 'bg-purple-50 text-purple-600' },
];

const recentOrders = [
  { id: '#ORD-001', customer: 'Alice Johnson', product: 'Action Hero Set', amount: '$45.99', status: 'DELIVERED' },
  { id: '#ORD-002', customer: 'Bob Smith', product: 'LEGO Classic', amount: '$29.99', status: 'SHIPPING' },
  { id: '#ORD-003', customer: 'Carol White', product: 'Plush Teddy Bear', amount: '$19.99', status: 'CONFIRMED' },
  { id: '#ORD-004', customer: 'David Lee', product: 'Science Kit', amount: '$54.99', status: 'PENDING' },
  { id: '#ORD-005', customer: 'Emma Davis', product: 'Drawing Set', amount: '$23.99', status: 'CANCELLED' },
];

const statusVariant: Record<string, 'success' | 'info' | 'warning' | 'danger' | 'default'> = {
  DELIVERED: 'success',
  SHIPPING: 'info',
  CONFIRMED: 'warning',
  PENDING: 'default',
  CANCELLED: 'danger',
};

const DashboardPage: React.FC = () => {

  return (
    <div className="flex min-h-screen bg-gray-50">
      <Sidebar />
      <main className="flex-1 p-8 overflow-y-auto">
        <div className="max-w-6xl mx-auto">
          {/* Header */}
          <div className="flex items-center justify-between mb-8">
            <div>
              <h1 className="text-2xl font-bold text-gray-900">Dashboard</h1>
              <p className="text-sm text-gray-500">Welcome back, Admin!</p>
            </div>
            <Button leftIcon={<Plus size={16} />}>Add Product</Button>
          </div>

          {/* Stats */}
          <div className="grid grid-cols-2 lg:grid-cols-4 gap-4 mb-8">
            {stats.map((stat) => (
              <div key={stat.label} className="bg-white rounded-2xl p-5 shadow-sm border border-gray-100">
                <div className="flex items-center justify-between mb-3">
                  <div className={`w-10 h-10 rounded-xl ${stat.color} flex items-center justify-center`}>
                    <stat.icon size={20} />
                  </div>
                  <span className="text-xs text-green-600 font-medium bg-green-50 px-2 py-1 rounded-full">
                    {stat.change}
                  </span>
                </div>
                <p className="text-2xl font-bold text-gray-900">{stat.value}</p>
                <p className="text-sm text-gray-500 mt-1">{stat.label}</p>
              </div>
            ))}
          </div>

          {/* Charts placeholder */}
          <div className="grid grid-cols-1 lg:grid-cols-3 gap-6 mb-8">
            <div className="lg:col-span-2 bg-white rounded-2xl p-6 shadow-sm border border-gray-100">
              <div className="flex items-center justify-between mb-6">
                <h2 className="font-semibold text-gray-900">Sales Overview</h2>
                <select className="text-sm border border-gray-200 rounded-lg px-3 py-1.5 focus:outline-none">
                  <option>Last 7 days</option>
                  <option>Last 30 days</option>
                  <option>Last 3 months</option>
                </select>
              </div>
              <div className="h-48 flex items-end justify-between gap-2">
                {['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'].map((day, i) => (
                  <div key={day} className="flex-1 flex flex-col items-center gap-2">
                    <div
                      className="w-full rounded-t-lg bg-rose-100 hover:bg-rose-200 transition-colors cursor-pointer"
                      style={{ height: `${[40, 65, 45, 80, 55, 90, 70][i]}%` }}
                      title={`${day}: $${[400, 650, 450, 800, 550, 900, 700][i]}`}
                    >
                      <div
                        className="w-full rounded-t-lg bg-rose-500"
                        style={{ height: `${[60, 70, 55, 75, 65, 80, 72][i]}%` }}
                      />
                    </div>
                    <span className="text-xs text-gray-400">{day}</span>
                  </div>
                ))}
              </div>
            </div>
            <div className="bg-white rounded-2xl p-6 shadow-sm border border-gray-100">
              <h2 className="font-semibold text-gray-900 mb-4">Top Categories</h2>
              <div className="space-y-3">
                {[
                  { name: 'Action Figures', pct: 35, color: 'bg-rose-500' },
                  { name: 'Board Games', pct: 25, color: 'bg-blue-500' },
                  { name: 'Educational', pct: 20, color: 'bg-green-500' },
                  { name: 'Dolls & Plush', pct: 15, color: 'bg-purple-500' },
                  { name: 'Other', pct: 5, color: 'bg-gray-300' },
                ].map((cat) => (
                  <div key={cat.name}>
                    <div className="flex justify-between text-sm mb-1">
                      <span className="text-gray-700">{cat.name}</span>
                      <span className="text-gray-500">{cat.pct}%</span>
                    </div>
                    <div className="h-2 bg-gray-100 rounded-full overflow-hidden">
                      <div className={`h-full ${cat.color} rounded-full`} style={{ width: `${cat.pct}%` }} />
                    </div>
                  </div>
                ))}
              </div>
            </div>
          </div>

          {/* Recent orders */}
          <div className="bg-white rounded-2xl shadow-sm border border-gray-100">
            <div className="flex items-center justify-between p-6 border-b border-gray-100">
              <h2 className="font-semibold text-gray-900">Recent Orders</h2>
              <div className="flex items-center gap-3">
                <div className="relative">
                  <Search size={14} className="absolute left-3 top-1/2 -translate-y-1/2 text-gray-400" />
                  <input
                    placeholder="Search orders..."
                    className="pl-8 pr-3 py-2 text-sm border border-gray-200 rounded-lg focus:outline-none w-48"
                  />
                </div>
                <Button variant="outline" size="sm">View All</Button>
              </div>
            </div>
            <div className="overflow-x-auto">
              <table className="w-full">
                <thead>
                  <tr className="border-b border-gray-50">
                    {['Order ID', 'Customer', 'Product', 'Amount', 'Status', 'Actions'].map((h) => (
                      <th key={h} className="px-6 py-3 text-left text-xs font-semibold text-gray-500 uppercase tracking-wider">
                        {h}
                      </th>
                    ))}
                  </tr>
                </thead>
                <tbody className="divide-y divide-gray-50">
                  {recentOrders.map((order) => (
                    <tr key={order.id} className="hover:bg-gray-50 transition-colors">
                      <td className="px-6 py-4 text-sm font-medium text-gray-900">{order.id}</td>
                      <td className="px-6 py-4 text-sm text-gray-700">{order.customer}</td>
                      <td className="px-6 py-4 text-sm text-gray-700">{order.product}</td>
                      <td className="px-6 py-4 text-sm font-semibold text-gray-900">{order.amount}</td>
                      <td className="px-6 py-4">
                        <Badge variant={statusVariant[order.status] || 'default'}>
                          {order.status}
                        </Badge>
                      </td>
                      <td className="px-6 py-4">
                        <div className="flex items-center gap-2">
                          <button className="p-1.5 text-gray-400 hover:text-blue-500 hover:bg-blue-50 rounded-lg transition-colors">
                            <Eye size={14} />
                          </button>
                          <button className="p-1.5 text-gray-400 hover:text-green-500 hover:bg-green-50 rounded-lg transition-colors">
                            <Edit size={14} />
                          </button>
                          <button className="p-1.5 text-gray-400 hover:text-red-500 hover:bg-red-50 rounded-lg transition-colors">
                            <Trash2 size={14} />
                          </button>
                        </div>
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          </div>
        </div>
      </main>
    </div>
  );
};

export default DashboardPage;
