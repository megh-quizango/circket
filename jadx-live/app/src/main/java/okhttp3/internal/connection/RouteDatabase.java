package okhttp3.internal.connection;

import e9.m0;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.s;
import okhttp3.Route;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class RouteDatabase {
    private final Set<Route> _failedRoutes = new LinkedHashSet();

    public final synchronized void connected(Route route) {
        s.g(route, "route");
        this._failedRoutes.remove(route);
    }

    public final synchronized void failed(Route failedRoute) {
        s.g(failedRoute, "failedRoute");
        this._failedRoutes.add(failedRoute);
    }

    public final synchronized Set<Route> getFailedRoutes() {
        return m0.W(this._failedRoutes);
    }

    public final synchronized boolean shouldPostpone(Route route) {
        s.g(route, "route");
        return this._failedRoutes.contains(route);
    }
}
