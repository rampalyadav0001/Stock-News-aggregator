import type { NextConfig } from "next";

const nextConfig: NextConfig = {
  transpilePackages: ["@marketpulse/shared", "@marketpulse/types", "@marketpulse/ui"]
};

export default nextConfig;

