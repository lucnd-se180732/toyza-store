/**
 * Home Page
 * Landing page with hero carousel, product sections, hot categories and features
 */

import React, { useState, useRef } from 'react';
import { Link } from 'react-router-dom';
import Slider from 'react-slick';
import 'slick-carousel/slick/slick.css';
import 'slick-carousel/slick/slick-theme.css';
import { ArrowRight, ChevronLeft, ChevronRight } from 'lucide-react';

import { AnnouncementBar } from '@components/layout/AnnouncementBar';
import { Header }          from '@components/layout/Header/Header';
import { Footer }          from '@components/layout/Footer';
import { BackToTop }       from '@components/layout/BackToTop';
import { HomeProductCard } from '@components/features/ProductCard/HomeProductCard';
import { ROUTES }          from '@utils/constants';
import { PRODUCTS }        from '@data/products';
import type { Product }    from '@/types/product.types';

// ─── Types ────────────────────────────────────────────────────────────────────

interface HeroSlide {
  id:       number;
  title:    string;
  subtitle: string;
  image:    string;
}

interface HotCategory {
  id:       number;
  title:    string;
  image:    string;
  category: string;
}

interface FeatureItem {
  icon:   string;
  title:  string;
  desc:   string;
  bg:     string;
  iconBg: string;
}

interface ProductSectionConfig {
  title:    string;
  products: (Product & { badge?: string; discount?: number })[];
  ref:      React.MutableRefObject<any>;
}

// ─── Static Data ───────────────────────────────────────���──────────────────────

const HERO_SLIDES: HeroSlide[] = [
  {
    id:       1,
    title:    'LEGO NINJAGO',
    subtitle: 'TUYỆT ĐỈNH NINJA',
    image:    'https://images.unsplash.com/photo-1557774394-de53f40ccb02?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&q=80&w=1080',
  },
  {
    id:       2,
    title:    'LEGO CLASSIC',
    subtitle: 'SÁNG TẠO KHÔNG GIỚI HẠN',
    image:    'https://images.unsplash.com/photo-1557774394-de53f40ccb02?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&q=80&w=1080',
  },
  {
    id:       3,
    title:    'ĐỒ CHƠI TẾT',
    subtitle: 'ƯU ĐÃI HẤP DẪN',
    image:    'https://images.unsplash.com/photo-1553158399-3796bdbc82fd?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&q=80&w=1080',
  },
];

const HOT_CATEGORIES: HotCategory[] = [
  {
    id:       1,
    title:    'Combo Vui Tết',
    image:    'https://images.unsplash.com/photo-1553158399-3796bdbc82fd?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&q=80&w=1080',
    category: 'Combo',
  },
  {
    id:       2,
    title:    'Quà Cho Bé Gái',
    image:    'https://images.unsplash.com/photo-1601361364311-950d35186297?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&q=80&w=1080',
    category: 'Dolls & Playsets',
  },
  {
    id:       3,
    title:    'Quà Cho Bé Trai',
    image:    'https://images.unsplash.com/photo-1546776230-bb86256870ce?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&q=80&w=1080',
    category: 'Robots & Tech',
  },
  {
    id:       4,
    title:    'Balo Múi - Học Kỳ II',
    image:    'https://images.unsplash.com/photo-1696563541384-bf48ecbaac45?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&q=80&w=1080',
    category: 'Educational Toys',
  },
];

const FEATURE_ITEMS: FeatureItem[] = [
  {
    icon:   '🚚',
    title:  'Miễn Phí Vận Chuyển',
    desc:   'Đơn hàng từ 500.000đ',
    bg:     'from-red-50 to-red-100',
    iconBg: 'bg-[#E53935]',
  },
  {
    icon:   '🔒',
    title:  'An Toàn & Chất Lượng',
    desc:   'Sản phẩm chính hãng 100%',
    bg:     'from-yellow-50 to-yellow-100',
    iconBg: 'bg-gradient-to-br from-yellow-400 to-yellow-500',
  },
  {
    icon:   '↩️',
    title:  'Đổi Trả Dễ Dàng',
    desc:   'Trong vòng 30 ngày',
    bg:     'from-blue-50 to-blue-100',
    iconBg: 'bg-blue-500',
  },
];

// ─── Slider Settings ──────────────────────────────────────────────────────────

const HERO_SETTINGS = {
  dots:            true,
  infinite:        true,
  speed:           800,
  slidesToShow:    1,
  slidesToScroll:  1,
  autoplay:        true,
  autoplaySpeed:   5000,
  arrows:          false,
};

const CAROUSEL_SETTINGS = {
  dots:           false,
  infinite:       true,
  speed:          500,
  slidesToShow:   4,
  slidesToScroll: 1,
  arrows:         false,
  responsive: [
    { breakpoint: 1280, settings: { slidesToShow: 3 } },
    { breakpoint: 768,  settings: { slidesToShow: 2 } },
    { breakpoint: 480,  settings: { slidesToShow: 1 } },
  ],
};

// ─── Sub-components ───────────────────────────────────────────────────────────

const ProductSection: React.FC<ProductSectionConfig> = ({ title, products, ref }) => (
    <section className="py-12 bg-[#E53935]">
      <div className="container mx-auto px-4">

        {/* Header */}
        <div className="text-center mb-8">
          <h2 className="text-3xl md:text-4xl font-bold text-yellow-300 mb-4 drop-shadow-lg">
            {title}
          </h2>
          <Link
              to={ROUTES.PRODUCTS}
              className="bg-gradient-to-r from-yellow-400 to-yellow-500 hover:from-yellow-500 hover:to-yellow-600 text-gray-900 font-bold px-8 py-3 rounded-full inline-flex items-center gap-2 transition-all shadow-lg"
          >
            Xem Thêm <ArrowRight className="w-5 h-5" />
          </Link>
        </div>

        {/* Carousel */}
        <div className="relative">
          <button
              onClick={() => ref.current?.slickPrev()}
              className="absolute -left-4 top-1/2 -translate-y-1/2 z-10 w-12 h-12 bg-gradient-to-br from-yellow-400 to-yellow-500 hover:from-yellow-500 hover:to-yellow-600 rounded-full flex items-center justify-center shadow-lg transition-all"
          >
            <ChevronLeft className="w-6 h-6 text-white" />
          </button>

          <Slider {...CAROUSEL_SETTINGS} ref={ref}>
            {products.map((product) => (
                <HomeProductCard key={product.id} product={product} />
            ))}
          </Slider>

          <button
              onClick={() => ref.current?.slickNext()}
              className="absolute -right-4 top-1/2 -translate-y-1/2 z-10 w-12 h-12 bg-gradient-to-br from-yellow-400 to-yellow-500 hover:from-yellow-500 hover:to-yellow-600 rounded-full flex items-center justify-center shadow-lg transition-all"
          >
            <ChevronRight className="w-6 h-6 text-white" />
          </button>
        </div>
      </div>
    </section>
);

// ─── Main Component ───────────────────────────────────────────────────────────

export const Home: React.FC = () => {
  const [heroSliderRef, setHeroSliderRef] = useState<any>(null);

  const tetSliderRef   = useRef<any>(null);
  const saleSliderRef  = useRef<any>(null);
  const comboSliderRef = useRef<any>(null);
  const citySliderRef  = useRef<any>(null);

  // ── Map products to each section ──────────────────────────────────────────
  const tetProducts = PRODUCTS.slice(0, 6).map((p, idx) => ({
    ...p,
    badge:    'Mua 1 Tặng 1',
    discount: ([20, 15, 20, 15, 20, 15] as const)[idx],
  }));

  const saleProducts = PRODUCTS.slice(6, 12).map((p, idx) => {
    const discounts = [25, 30, 25, 30, 25, 30] as const;
    return {
      ...p,
      discount: discounts[idx],
      badge:    `-${discounts[idx]}%`,
    };
  });

  const comboProducts = PRODUCTS.slice(12, 18).map((p) => ({
    ...p,
    badge:    'Mua 2 giảm 20%',
    discount: 20,
  }));

  const cityProducts = PRODUCTS.slice(18, 24).map((p, idx) => ({
    ...p,
    discount: ([25, 30, 25, 30, 25, 30] as const)[idx],
    badge:    idx % 2 === 0 ? 'Mua Hàng 1' : '-30%',
  }));

  // ── Product sections config ────────────────────────────────────────────────
  const PRODUCT_SECTIONS: ProductSectionConfig[] = [
    { title: '🧧 LEGO TẾT NGUYÊN ĐÁN 🧧', products: tetProducts,   ref: tetSliderRef   },
    { title: '⚡ Mua Sớm Giảm Sâu ⚡',      products: saleProducts,  ref: saleSliderRef  },
    { title: '🎁 Combo Vui Tết 🎁',          products: comboProducts, ref: comboSliderRef },
    { title: '🏙️ LEGO CITY 🏙️',             products: cityProducts,  ref: citySliderRef  },
  ];

  return (
      <div className="min-h-screen bg-[#E53935]">
        <AnnouncementBar />
        <Header />

        {/* ── Hero Carousel ──────────────────────────────────────────────── */}
        <section className="relative overflow-hidden py-4">
          <div className="container mx-auto px-4">
            <div className="relative">

              {/* Prev Arrow */}
              <button
                  onClick={() => heroSliderRef?.slickPrev()}
                  className="absolute left-2 top-1/2 -translate-y-1/2 z-10 w-12 h-12 bg-gradient-to-br from-yellow-400 to-yellow-500 hover:from-yellow-500 hover:to-yellow-600 rounded-full flex items-center justify-center shadow-lg transition-all"
              >
                <ChevronLeft className="w-6 h-6 text-white" />
              </button>

              <Slider {...HERO_SETTINGS} ref={setHeroSliderRef}>
                {HERO_SLIDES.map((slide) => (
                    <div key={slide.id}>
                      <div className="px-2">
                        <div className="relative rounded-3xl overflow-hidden shadow-2xl">

                          {/* Decorative elements */}
                          <div className="absolute top-4 left-4 z-10 animate-pulse text-6xl opacity-80">🌸</div>
                          <div className="absolute top-8 right-8 z-10 animate-pulse delay-100 text-5xl opacity-70">🌸</div>
                          <div className="absolute bottom-8 left-12 z-10 animate-pulse delay-200 text-4xl opacity-60">🧧</div>
                          <div className="absolute bottom-12 right-12 z-10 animate-pulse delay-300 text-5xl opacity-70">🏮</div>

                          {/* Slide Image */}
                          <img
                              src={slide.image}
                              alt={slide.title}
                              className="w-full h-[400px] md:h-[500px] object-cover"
                          />

                          {/* CTA Buttons */}
                          <div className="absolute bottom-8 left-1/2 -translate-x-1/2 flex flex-wrap justify-center gap-3 z-10">
                            {(['FREESHIP TOÀN QUỐC 500K', 'NHÀ TỐC ĐỘ', 'MUA NGAY'] as const).map((label) => (
                                <Link
                                    key={label}
                                    to={ROUTES.PRODUCTS}
                                    className="bg-gradient-to-r from-yellow-600 to-yellow-500 hover:from-yellow-700 hover:to-yellow-600 text-white font-bold px-6 py-3 rounded-full transition-all shadow-lg text-sm md:text-base"
                                >
                                  {label}
                                </Link>
                            ))}
                          </div>
                        </div>
                      </div>
                    </div>
                ))}
              </Slider>

              {/* Next Arrow */}
              <button
                  onClick={() => heroSliderRef?.slickNext()}
                  className="absolute right-2 top-1/2 -translate-y-1/2 z-10 w-12 h-12 bg-gradient-to-br from-yellow-400 to-yellow-500 hover:from-yellow-500 hover:to-yellow-600 rounded-full flex items-center justify-center shadow-lg transition-all"
              >
                <ChevronRight className="w-6 h-6 text-white" />
              </button>
            </div>
          </div>
        </section>

        {/* ── LEGO Tết & Mua Sớm Giảm Sâu ──────────────────────────────── */}
        <ProductSection
            title={PRODUCT_SECTIONS[0].title}
            products={PRODUCT_SECTIONS[0].products}
            ref={PRODUCT_SECTIONS[0].ref}
        />
        <ProductSection
            title={PRODUCT_SECTIONS[1].title}
            products={PRODUCT_SECTIONS[1].products}
            ref={PRODUCT_SECTIONS[1].ref}
        />

        {/* ── Danh Mục HOT ───────────────────────────────────────────────── */}
        <section className="py-12 bg-[#E53935]">
          <div className="container mx-auto px-4">
            <div className="text-center mb-8">
              <h2 className="text-3xl md:text-4xl font-bold text-yellow-300 mb-4 drop-shadow-lg">
                🔥 Danh Mục HOT 🔥
              </h2>
            </div>

            <div className="grid grid-cols-2 md:grid-cols-4 gap-4 md:gap-6">
              {HOT_CATEGORIES.map((category) => (
                  <Link
                      key={category.id}
                      to={`${ROUTES.PRODUCTS}?category=${encodeURIComponent(category.category)}`}
                      className="group relative bg-gradient-to-br from-yellow-400 via-yellow-300 to-yellow-200 rounded-3xl overflow-hidden shadow-xl hover:shadow-2xl transition-all duration-300 hover:-translate-y-2 aspect-[3/4] block"
                  >
                    {/* Corner decorations */}
                    <div className="absolute top-2 left-2 text-3xl opacity-60 z-10">🧧</div>
                    <div className="absolute top-2 right-2 text-3xl opacity-60 z-10">🎊</div>

                    {/* Image */}
                    <div className="relative w-full h-2/3 p-4">
                      <div className="w-full h-full rounded-2xl overflow-hidden bg-white shadow-md">
                        <img
                            src={category.image}
                            alt={category.title}
                            className="w-full h-full object-cover group-hover:scale-110 transition-transform duration-500"
                        />
                      </div>
                    </div>

                    {/* Title */}
                    <div className="relative px-4 pb-4">
                      <h3 className="text-base md:text-lg font-bold text-gray-900 mb-2">
                        {category.title}
                      </h3>
                    </div>

                    {/* Bottom icon */}
                    <div className="absolute bottom-2 left-1/2 -translate-x-1/2">
                      <div className="w-12 h-12 bg-[#E53935] rounded-full flex items-center justify-center shadow-lg">
                        <span className="text-2xl">🎁</span>
                      </div>
                    </div>
                  </Link>
              ))}
            </div>
          </div>
        </section>

        {/* ── Combo Vui Tết & LEGO CITY ──────────────────────────────────── */}
        <ProductSection
            title={PRODUCT_SECTIONS[2].title}
            products={PRODUCT_SECTIONS[2].products}
            ref={PRODUCT_SECTIONS[2].ref}
        />
        <ProductSection
            title={PRODUCT_SECTIONS[3].title}
            products={PRODUCT_SECTIONS[3].products}
            ref={PRODUCT_SECTIONS[3].ref}
        />

        {/* ── Features Section ───────────────────────────────────────────── */}
        <section className="py-16 bg-white">
          <div className="container mx-auto px-4">
            <div className="grid md:grid-cols-3 gap-8">
              {FEATURE_ITEMS.map(({ icon, title, desc, bg, iconBg }) => (
                  <div
                      key={title}
                      className={`bg-gradient-to-br ${bg} rounded-2xl p-8 text-center hover:shadow-xl transition-shadow`}
                  >
                    <div className={`w-16 h-16 ${iconBg} rounded-2xl flex items-center justify-center mx-auto mb-4 shadow-md`}>
                      <span className="text-3xl">{icon}</span>
                    </div>
                    <h3 className="text-xl font-bold text-gray-900 mb-2">{title}</h3>
                    <p className="text-gray-600">{desc}</p>
                  </div>
              ))}
            </div>
          </div>
        </section>

        <BackToTop />
        <Footer />
      </div>
  );
};

export default Home;