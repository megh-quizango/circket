package okhttp3;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class EventListener {
    public static final Companion Companion = new Companion(null);
    public static final EventListener NONE = new EventListener() { // from class: okhttp3.EventListener$Companion$NONE$1
    };

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AggregateEventListener extends EventListener {
        private final EventListener[] eventListeners;

        public AggregateEventListener(EventListener[] eventListeners) {
            s.g(eventListeners, "eventListeners");
            this.eventListeners = eventListeners;
        }

        @Override // okhttp3.EventListener
        public void cacheConditionalHit(Call call, Response cachedResponse) {
            s.g(call, "call");
            s.g(cachedResponse, "cachedResponse");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.cacheConditionalHit(call, cachedResponse);
            }
        }

        @Override // okhttp3.EventListener
        public void cacheHit(Call call, Response response) {
            s.g(call, "call");
            s.g(response, "response");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.cacheHit(call, response);
            }
        }

        @Override // okhttp3.EventListener
        public void cacheMiss(Call call) {
            s.g(call, "call");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.cacheMiss(call);
            }
        }

        @Override // okhttp3.EventListener
        public void callEnd(Call call) {
            s.g(call, "call");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.callEnd(call);
            }
        }

        @Override // okhttp3.EventListener
        public void callFailed(Call call, IOException ioe) {
            s.g(call, "call");
            s.g(ioe, "ioe");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.callFailed(call, ioe);
            }
        }

        @Override // okhttp3.EventListener
        public void callStart(Call call) {
            s.g(call, "call");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.callStart(call);
            }
        }

        @Override // okhttp3.EventListener
        public void canceled(Call call) {
            s.g(call, "call");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.canceled(call);
            }
        }

        @Override // okhttp3.EventListener
        public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
            s.g(call, "call");
            s.g(inetSocketAddress, "inetSocketAddress");
            s.g(proxy, "proxy");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.connectEnd(call, inetSocketAddress, proxy, protocol);
            }
        }

        @Override // okhttp3.EventListener
        public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException ioe) {
            s.g(call, "call");
            s.g(inetSocketAddress, "inetSocketAddress");
            s.g(proxy, "proxy");
            s.g(ioe, "ioe");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.connectFailed(call, inetSocketAddress, proxy, protocol, ioe);
            }
        }

        @Override // okhttp3.EventListener
        public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
            s.g(call, "call");
            s.g(inetSocketAddress, "inetSocketAddress");
            s.g(proxy, "proxy");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.connectStart(call, inetSocketAddress, proxy);
            }
        }

        @Override // okhttp3.EventListener
        public void connectionAcquired(Call call, Connection connection) {
            s.g(call, "call");
            s.g(connection, "connection");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.connectionAcquired(call, connection);
            }
        }

        @Override // okhttp3.EventListener
        public void connectionReleased(Call call, Connection connection) {
            s.g(call, "call");
            s.g(connection, "connection");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.connectionReleased(call, connection);
            }
        }

        @Override // okhttp3.EventListener
        public void dispatcherQueueEnd(Call call, Dispatcher dispatcher) {
            s.g(call, "call");
            s.g(dispatcher, "dispatcher");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.dispatcherQueueEnd(call, dispatcher);
            }
        }

        @Override // okhttp3.EventListener
        public void dispatcherQueueStart(Call call, Dispatcher dispatcher) {
            s.g(call, "call");
            s.g(dispatcher, "dispatcher");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.dispatcherQueueStart(call, dispatcher);
            }
        }

        @Override // okhttp3.EventListener
        public void dnsEnd(Call call, String domainName, List<InetAddress> inetAddressList) {
            s.g(call, "call");
            s.g(domainName, "domainName");
            s.g(inetAddressList, "inetAddressList");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.dnsEnd(call, domainName, inetAddressList);
            }
        }

        @Override // okhttp3.EventListener
        public void dnsStart(Call call, String domainName) {
            s.g(call, "call");
            s.g(domainName, "domainName");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.dnsStart(call, domainName);
            }
        }

        @Override // okhttp3.EventListener
        public void followUpDecision(Call call, Response networkResponse, Request request) {
            s.g(call, "call");
            s.g(networkResponse, "networkResponse");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.followUpDecision(call, networkResponse, request);
            }
        }

        public final EventListener[] getEventListeners() {
            return this.eventListeners;
        }

        @Override // okhttp3.EventListener
        public void proxySelectEnd(Call call, HttpUrl url, List<Proxy> proxies) {
            s.g(call, "call");
            s.g(url, "url");
            s.g(proxies, "proxies");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.proxySelectEnd(call, url, proxies);
            }
        }

        @Override // okhttp3.EventListener
        public void proxySelectStart(Call call, HttpUrl url) {
            s.g(call, "call");
            s.g(url, "url");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.proxySelectStart(call, url);
            }
        }

        @Override // okhttp3.EventListener
        public void requestBodyEnd(Call call, long j10) {
            s.g(call, "call");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.requestBodyEnd(call, j10);
            }
        }

        @Override // okhttp3.EventListener
        public void requestBodyStart(Call call) {
            s.g(call, "call");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.requestBodyStart(call);
            }
        }

        @Override // okhttp3.EventListener
        public void requestFailed(Call call, IOException ioe) {
            s.g(call, "call");
            s.g(ioe, "ioe");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.requestFailed(call, ioe);
            }
        }

        @Override // okhttp3.EventListener
        public void requestHeadersEnd(Call call, Request request) {
            s.g(call, "call");
            s.g(request, "request");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.requestHeadersEnd(call, request);
            }
        }

        @Override // okhttp3.EventListener
        public void requestHeadersStart(Call call) {
            s.g(call, "call");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.requestHeadersStart(call);
            }
        }

        @Override // okhttp3.EventListener
        public void responseBodyEnd(Call call, long j10) {
            s.g(call, "call");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.responseBodyEnd(call, j10);
            }
        }

        @Override // okhttp3.EventListener
        public void responseBodyStart(Call call) {
            s.g(call, "call");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.responseBodyStart(call);
            }
        }

        @Override // okhttp3.EventListener
        public void responseFailed(Call call, IOException ioe) {
            s.g(call, "call");
            s.g(ioe, "ioe");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.responseFailed(call, ioe);
            }
        }

        @Override // okhttp3.EventListener
        public void responseHeadersEnd(Call call, Response response) {
            s.g(call, "call");
            s.g(response, "response");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.responseHeadersEnd(call, response);
            }
        }

        @Override // okhttp3.EventListener
        public void responseHeadersStart(Call call) {
            s.g(call, "call");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.responseHeadersStart(call);
            }
        }

        @Override // okhttp3.EventListener
        public void retryDecision(Call call, IOException exception, boolean z10) {
            s.g(call, "call");
            s.g(exception, "exception");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.retryDecision(call, exception, z10);
            }
        }

        @Override // okhttp3.EventListener
        public void satisfactionFailure(Call call, Response response) {
            s.g(call, "call");
            s.g(response, "response");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.satisfactionFailure(call, response);
            }
        }

        @Override // okhttp3.EventListener
        public void secureConnectEnd(Call call, Handshake handshake) {
            s.g(call, "call");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.secureConnectEnd(call, handshake);
            }
        }

        @Override // okhttp3.EventListener
        public void secureConnectStart(Call call) {
            s.g(call, "call");
            for (EventListener eventListener : this.eventListeners) {
                eventListener.secureConnectStart(call);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public interface Factory {
        EventListener create(Call call);
    }

    public void cacheConditionalHit(Call call, Response cachedResponse) {
        s.g(call, "call");
        s.g(cachedResponse, "cachedResponse");
    }

    public void cacheHit(Call call, Response response) {
        s.g(call, "call");
        s.g(response, "response");
    }

    public void cacheMiss(Call call) {
        s.g(call, "call");
    }

    public void callEnd(Call call) {
        s.g(call, "call");
    }

    public void callFailed(Call call, IOException ioe) {
        s.g(call, "call");
        s.g(ioe, "ioe");
    }

    public void callStart(Call call) {
        s.g(call, "call");
    }

    public void canceled(Call call) {
        s.g(call, "call");
    }

    public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        s.g(call, "call");
        s.g(inetSocketAddress, "inetSocketAddress");
        s.g(proxy, "proxy");
    }

    public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException ioe) {
        s.g(call, "call");
        s.g(inetSocketAddress, "inetSocketAddress");
        s.g(proxy, "proxy");
        s.g(ioe, "ioe");
    }

    public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        s.g(call, "call");
        s.g(inetSocketAddress, "inetSocketAddress");
        s.g(proxy, "proxy");
    }

    public void connectionAcquired(Call call, Connection connection) {
        s.g(call, "call");
        s.g(connection, "connection");
    }

    public void connectionReleased(Call call, Connection connection) {
        s.g(call, "call");
        s.g(connection, "connection");
    }

    public void dispatcherQueueEnd(Call call, Dispatcher dispatcher) {
        s.g(call, "call");
        s.g(dispatcher, "dispatcher");
    }

    public void dispatcherQueueStart(Call call, Dispatcher dispatcher) {
        s.g(call, "call");
        s.g(dispatcher, "dispatcher");
    }

    public void dnsEnd(Call call, String domainName, List<InetAddress> inetAddressList) {
        s.g(call, "call");
        s.g(domainName, "domainName");
        s.g(inetAddressList, "inetAddressList");
    }

    public void dnsStart(Call call, String domainName) {
        s.g(call, "call");
        s.g(domainName, "domainName");
    }

    public void followUpDecision(Call call, Response networkResponse, Request request) {
        s.g(call, "call");
        s.g(networkResponse, "networkResponse");
    }

    public final EventListener plus(EventListener other) {
        s.g(other, "other");
        EventListener eventListener = NONE;
        if (this == eventListener) {
            return other;
        }
        EventListener[] eventListeners = this instanceof AggregateEventListener ? ((AggregateEventListener) this).getEventListeners() : new EventListener[]{this};
        if (other == eventListener) {
            return this;
        }
        EventListener[] elements = other instanceof AggregateEventListener ? ((AggregateEventListener) other).getEventListeners() : new EventListener[]{other};
        s.g(eventListeners, "<this>");
        s.g(elements, "elements");
        int length = eventListeners.length;
        int length2 = elements.length;
        Object[] objArrCopyOf = Arrays.copyOf(eventListeners, length + length2);
        System.arraycopy(elements, 0, objArrCopyOf, length, length2);
        s.d(objArrCopyOf);
        return new AggregateEventListener((EventListener[]) objArrCopyOf);
    }

    public void proxySelectEnd(Call call, HttpUrl url, List<Proxy> proxies) {
        s.g(call, "call");
        s.g(url, "url");
        s.g(proxies, "proxies");
    }

    public void proxySelectStart(Call call, HttpUrl url) {
        s.g(call, "call");
        s.g(url, "url");
    }

    public void requestBodyEnd(Call call, long j10) {
        s.g(call, "call");
    }

    public void requestBodyStart(Call call) {
        s.g(call, "call");
    }

    public void requestFailed(Call call, IOException ioe) {
        s.g(call, "call");
        s.g(ioe, "ioe");
    }

    public void requestHeadersEnd(Call call, Request request) {
        s.g(call, "call");
        s.g(request, "request");
    }

    public void requestHeadersStart(Call call) {
        s.g(call, "call");
    }

    public void responseBodyEnd(Call call, long j10) {
        s.g(call, "call");
    }

    public void responseBodyStart(Call call) {
        s.g(call, "call");
    }

    public void responseFailed(Call call, IOException ioe) {
        s.g(call, "call");
        s.g(ioe, "ioe");
    }

    public void responseHeadersEnd(Call call, Response response) {
        s.g(call, "call");
        s.g(response, "response");
    }

    public void responseHeadersStart(Call call) {
        s.g(call, "call");
    }

    public void retryDecision(Call call, IOException exception, boolean z10) {
        s.g(call, "call");
        s.g(exception, "exception");
    }

    public void satisfactionFailure(Call call, Response response) {
        s.g(call, "call");
        s.g(response, "response");
    }

    public void secureConnectEnd(Call call, Handshake handshake) {
        s.g(call, "call");
    }

    public void secureConnectStart(Call call) {
        s.g(call, "call");
    }
}
