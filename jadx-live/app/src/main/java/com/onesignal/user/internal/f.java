package com.onesignal.user.internal;

import com.onesignal.common.h;
import com.onesignal.common.modeling.g;
import com.onesignal.common.modeling.j;
import d9.r0;
import e9.a1;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class f implements r7.a, g {
    private final v7.b _identityModelStore;
    private final j5.a _languageContext;
    private final com.onesignal.user.internal.properties.b _propertiesModelStore;
    private final a8.b _subscriptionManager;
    private final com.onesignal.common.events.b changeHandlersNotifier;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends t implements s9.c {
        final /* synthetic */ b8.c $newUserState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(b8.c cVar) {
            super(1);
            this.$newUserState = cVar;
        }

        @Override // s9.c
        public /* synthetic */ Object invoke(Object obj) {
            if (obj != null) {
                throw new ClassCastException();
            }
            invoke((b8.a) null);
            return r0.f1833a;
        }

        public final void invoke(b8.a it) {
            s.g(it, "it");
            new b8.b(this.$newUserState);
            it.a();
        }
    }

    public f(a8.b _subscriptionManager, v7.b _identityModelStore, com.onesignal.user.internal.properties.b _propertiesModelStore, j5.a _languageContext) {
        s.g(_subscriptionManager, "_subscriptionManager");
        s.g(_identityModelStore, "_identityModelStore");
        s.g(_propertiesModelStore, "_propertiesModelStore");
        s.g(_languageContext, "_languageContext");
        this._subscriptionManager = _subscriptionManager;
        this._identityModelStore = _identityModelStore;
        this._propertiesModelStore = _propertiesModelStore;
        this._languageContext = _languageContext;
        this.changeHandlersNotifier = new com.onesignal.common.events.b();
        _identityModelStore.subscribe((g) this);
    }

    private final v7.a get_identityModel() {
        return (v7.a) this._identityModelStore.getModel();
    }

    private final com.onesignal.user.internal.properties.a get_propertiesModel() {
        return (com.onesignal.user.internal.properties.a) this._propertiesModelStore.getModel();
    }

    @Override // r7.a
    public void addAlias(String label, String id) {
        s.g(label, "label");
        s.g(id, "id");
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "setAlias(label: " + label + ", id: " + id + ')');
        if (label.length() == 0) {
            com.onesignal.debug.internal.logging.b.log(s5.c.ERROR, "Cannot add empty alias");
        } else if (label.equals("onesignal_id")) {
            com.onesignal.debug.internal.logging.b.log(s5.c.ERROR, "Cannot add 'onesignal_id' alias");
        } else {
            get_identityModel().put(label, id);
        }
    }

    @Override // r7.a
    public void addAliases(Map<String, String> aliases) {
        s.g(aliases, "aliases");
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "addAliases(aliases: " + aliases);
        for (Map.Entry<String, String> entry : aliases.entrySet()) {
            if (entry.getKey().length() == 0) {
                com.onesignal.debug.internal.logging.b.log(s5.c.ERROR, "Cannot add empty alias");
                return;
            } else if (s.b(entry.getKey(), "onesignal_id")) {
                com.onesignal.debug.internal.logging.b.log(s5.c.ERROR, "Cannot add 'onesignal_id' alias");
                return;
            }
        }
        for (Map.Entry<String, String> entry2 : aliases.entrySet()) {
            get_identityModel().put(entry2.getKey(), entry2.getValue());
        }
    }

    @Override // r7.a
    public void addEmail(String email) {
        s.g(email, "email");
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "addEmail(email: " + email + ')');
        if (h.INSTANCE.isValidEmail(email)) {
            this._subscriptionManager.addEmailSubscription(email);
        } else {
            com.onesignal.debug.internal.logging.b.log(s5.c.ERROR, "Cannot add invalid email address as subscription: ".concat(email));
        }
    }

    @Override // r7.a
    public void addObserver(b8.a observer) {
        s.g(observer, "observer");
        this.changeHandlersNotifier.subscribe(observer);
    }

    @Override // r7.a
    public void addSms(String sms) {
        s.g(sms, "sms");
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "addSms(sms: " + sms + ')');
        if (h.INSTANCE.isValidPhoneNumber(sms)) {
            this._subscriptionManager.addSmsSubscription(sms);
        } else {
            com.onesignal.debug.internal.logging.b.log(s5.c.ERROR, "Cannot add invalid sms number as subscription: ".concat(sms));
        }
    }

    @Override // r7.a
    public void addTag(String key, String value) {
        s.g(key, "key");
        s.g(value, "value");
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "setTag(key: " + key + ", value: " + value + ')');
        if (key.length() == 0) {
            com.onesignal.debug.internal.logging.b.log(s5.c.ERROR, "Cannot add tag with empty key");
        } else {
            get_propertiesModel().getTags().put(key, value);
        }
    }

    @Override // r7.a
    public void addTags(Map<String, String> tags) {
        s.g(tags, "tags");
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "setTags(tags: " + tags + ')');
        Iterator<Map.Entry<String, String>> it = tags.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().length() == 0) {
                com.onesignal.debug.internal.logging.b.log(s5.c.ERROR, "Cannot add tag with empty key");
                return;
            }
        }
        for (Map.Entry<String, String> entry : tags.entrySet()) {
            get_propertiesModel().getTags().put(entry.getKey(), entry.getValue());
        }
    }

    public final Map<String, String> getAliases() {
        v7.a aVar = get_identityModel();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : aVar.entrySet()) {
            if (!s.b(entry.getKey(), "id")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return a1.j(linkedHashMap);
    }

    public final com.onesignal.common.events.b getChangeHandlersNotifier() {
        return this.changeHandlersNotifier;
    }

    @Override // r7.a
    public String getExternalId() {
        String externalId = get_identityModel().getExternalId();
        return externalId == null ? "" : externalId;
    }

    @Override // r7.a
    public String getOnesignalId() {
        return com.onesignal.common.d.INSTANCE.isLocalId(get_identityModel().getOnesignalId()) ? "" : get_identityModel().getOnesignalId();
    }

    @Override // r7.a
    public c8.b getPushSubscription() {
        return this._subscriptionManager.getSubscriptions().getPush();
    }

    public final a8.c getSubscriptions() {
        return this._subscriptionManager.getSubscriptions();
    }

    @Override // r7.a
    public Map<String, String> getTags() {
        return a1.j(get_propertiesModel().getTags());
    }

    @Override // com.onesignal.common.modeling.g
    public void onModelReplaced(v7.a model, String tag) {
        s.g(model, "model");
        s.g(tag, "tag");
    }

    @Override // com.onesignal.common.modeling.g
    public void onModelUpdated(j args, String tag) {
        s.g(args, "args");
        s.g(tag, "tag");
        if (s.b(args.getProperty(), "onesignal_id")) {
            this.changeHandlersNotifier.fire(new a(new b8.c(String.valueOf(args.getNewValue()), getExternalId())));
        }
    }

    @Override // r7.a
    public void removeAlias(String label) {
        s.g(label, "label");
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "removeAlias(label: " + label + ')');
        if (label.length() == 0) {
            com.onesignal.debug.internal.logging.b.log(s5.c.ERROR, "Cannot remove empty alias");
        } else if (label.equals("onesignal_id")) {
            com.onesignal.debug.internal.logging.b.log(s5.c.ERROR, "Cannot remove 'onesignal_id' alias");
        } else {
            get_identityModel().remove((Object) label);
        }
    }

    @Override // r7.a
    public void removeAliases(Collection<String> labels) {
        s.g(labels, "labels");
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "removeAliases(labels: " + labels + ')');
        Collection<String> collection = labels;
        for (String str : collection) {
            if (str.length() == 0) {
                com.onesignal.debug.internal.logging.b.log(s5.c.ERROR, "Cannot remove empty alias");
                return;
            } else if (s.b(str, "onesignal_id")) {
                com.onesignal.debug.internal.logging.b.log(s5.c.ERROR, "Cannot remove 'onesignal_id' alias");
                return;
            }
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            get_identityModel().remove(it.next());
        }
    }

    @Override // r7.a
    public void removeEmail(String email) {
        s.g(email, "email");
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "removeEmail(email: " + email + ')');
        if (h.INSTANCE.isValidEmail(email)) {
            this._subscriptionManager.removeEmailSubscription(email);
        } else {
            com.onesignal.debug.internal.logging.b.log(s5.c.ERROR, "Cannot remove invalid email address as subscription: ".concat(email));
        }
    }

    @Override // r7.a
    public void removeObserver(b8.a observer) {
        s.g(observer, "observer");
        this.changeHandlersNotifier.unsubscribe(observer);
    }

    @Override // r7.a
    public void removeSms(String sms) {
        s.g(sms, "sms");
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "removeSms(sms: " + sms + ')');
        if (h.INSTANCE.isValidPhoneNumber(sms)) {
            this._subscriptionManager.removeSmsSubscription(sms);
        } else {
            com.onesignal.debug.internal.logging.b.log(s5.c.ERROR, "Cannot remove invalid sms number as subscription: ".concat(sms));
        }
    }

    @Override // r7.a
    public void removeTag(String key) {
        s.g(key, "key");
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "removeTag(key: " + key + ')');
        if (key.length() == 0) {
            com.onesignal.debug.internal.logging.b.log(s5.c.ERROR, "Cannot remove tag with empty key");
        } else {
            get_propertiesModel().getTags().remove((Object) key);
        }
    }

    @Override // r7.a
    public void removeTags(Collection<String> keys) {
        s.g(keys, "keys");
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "removeTags(keys: " + keys + ')');
        Collection<String> collection = keys;
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).length() == 0) {
                com.onesignal.debug.internal.logging.b.log(s5.c.ERROR, "Cannot remove tag with empty key");
                return;
            }
        }
        Iterator<T> it2 = collection.iterator();
        while (it2.hasNext()) {
            get_propertiesModel().getTags().remove(it2.next());
        }
    }

    @Override // r7.a
    public void setLanguage(String value) {
        s.g(value, "value");
        this._languageContext.setLanguage(value);
    }
}
