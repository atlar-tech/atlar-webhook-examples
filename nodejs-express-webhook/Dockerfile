FROM node:24@sha256:2eff7bfe375e165896a9398f15ec98647a1882909c9fb31fca16dd3e1dfe3624
WORKDIR /usr/src/app

COPY package*.json ./
RUN npm install

COPY . .
CMD [ "node", "app.js" ]
