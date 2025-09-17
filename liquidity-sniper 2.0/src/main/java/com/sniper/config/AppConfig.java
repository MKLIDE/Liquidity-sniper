package com.sniper.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "")
public class AppConfig {

    private Rpc rpc = new Rpc();
    private Telegram telegram = new Telegram();
    private Redis redis = new Redis();
    private Dex dex = new Dex();

    public Rpc getRpc() { return rpc; }
    public void setRpc(Rpc rpc) { this.rpc = rpc; }

    public Telegram getTelegram() { return telegram; }
    public void setTelegram(Telegram telegram) { this.telegram = telegram; }

    public Redis getRedis() { return redis; }
    public void setRedis(Redis redis) { this.redis = redis; }

    public Dex getDex() { return dex; }
    public void setDex(Dex dex) { this.dex = dex; }

    // ---------------- Nested Classes ----------------
    public static class Rpc {
        private Eth eth = new Eth();
        private Sol sol = new Sol();

        public Eth getEth() { return eth; }
        public void setEth(Eth eth) { this.eth = eth; }

        public Sol getSol() { return sol; }
        public void setSol(Sol sol) { this.sol = sol; }

        public static class Eth { 
            private String url; 
            private String websocketUrl;
            public String getUrl() { return url; } 
            public void setUrl(String url) { this.url = url; } 
            public String getWebsocketUrl() { return websocketUrl; } 
            public void setWebsocketUrl(String websocketUrl) { this.websocketUrl = websocketUrl; }
        }
        public static class Sol { 
            private String url; 
            public String getUrl() { return url; } 
            public void setUrl(String url) { this.url = url; } 
        }
    }

    public static class Telegram {
        private Bot bot = new Bot();
        private Chat chat = new Chat();

        public Bot getBot() { return bot; }
        public void setBot(Bot bot) { this.bot = bot; }

        public Chat getChat() { return chat; }
        public void setChat(Chat chat) { this.chat = chat; }

        public static class Bot { 
            private String token; 
            public String getToken() { return token; } 
            public void setToken(String token) { this.token = token; } 
        }
        public static class Chat { 
            private String id; 
            public String getId() { return id; } 
            public void setId(String id) { this.id = id; } 
        }
    }

    public static class Redis {
        private String host;
        private int port;
        public String getHost() { return host; }
        public void setHost(String host) { this.host = host; }
        public int getPort() { return port; }
        public void setPort(int port) { this.port = port; }
    }

    public static class Dex {
        private String ethPoolAddress;
        private String ethPair;
        private String solPair;
        private String solProgramOrPool;

        public String getEthPoolAddress() { return ethPoolAddress; }
        public void setEthPoolAddress(String ethPoolAddress) { this.ethPoolAddress = ethPoolAddress; }

        public String getEthPair() { return ethPair; }
        public void setEthPair(String ethPair) { this.ethPair = ethPair; }

        public String getSolPair() { return solPair; }
        public void setSolPair(String solPair) { this.solPair = solPair; }

        public String getSolProgramOrPool() { return solProgramOrPool; }
        public void setSolProgramOrPool(String solProgramOrPool) { this.solProgramOrPool = solProgramOrPool; }
    }
}
