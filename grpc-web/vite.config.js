import { defineConfig } from 'vite';

export default defineConfig({
  root: './',               // 프로젝트 루트
  build: {
    outDir: '../grpc/src/main/resources/static', // Spring Boot static 폴더
    emptyOutDir: true,      // 기존 파일 제거
  }
});
