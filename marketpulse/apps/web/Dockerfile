FROM node:22-alpine AS deps
WORKDIR /app
COPY package.json pnpm-workspace.yaml ./
COPY apps/web/package.json apps/web/package.json
COPY packages packages
RUN corepack enable && pnpm install --frozen-lockfile=false

FROM deps AS build
COPY apps/web apps/web
RUN pnpm --filter @marketpulse/web build

FROM node:22-alpine
WORKDIR /app
ENV NODE_ENV=production
COPY --from=build /app ./
RUN corepack enable
EXPOSE 3000
CMD ["pnpm", "--filter", "@marketpulse/web", "start"]
