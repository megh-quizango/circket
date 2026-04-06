package com.google.firebase.sessions;

import android.content.Context;
import android.os.Process;
import com.google.firebase.sessions.ProcessDataManager;
import d9.l;
import d9.m;
import d9.q;
import e9.a1;
import e9.z0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@Singleton
public final class ProcessDataManagerImpl implements ProcessDataManager {
    private final Context appContext;
    private boolean hasGeneratedSession;
    private final int myPid;
    private final l myProcessDetails$delegate;
    private final l myProcessName$delegate;
    private final l myUuid$delegate;

    @Inject
    public ProcessDataManagerImpl(Context appContext, UuidGenerator uuidGenerator) {
        s.g(appContext, "appContext");
        s.g(uuidGenerator, "uuidGenerator");
        this.appContext = appContext;
        final int i10 = 0;
        this.myProcessName$delegate = m.b(new s9.a(this) { // from class: com.google.firebase.sessions.e
            public final /* synthetic */ ProcessDataManagerImpl k;

            {
                this.k = this;
            }

            @Override // s9.a
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        return ProcessDataManagerImpl.myProcessName_delegate$lambda$0(this.k);
                    default:
                        return ProcessDataManagerImpl.myProcessDetails_delegate$lambda$2(this.k);
                }
            }
        });
        this.myPid = Process.myPid();
        this.myUuid$delegate = m.b(new c(uuidGenerator, 2));
        final int i11 = 1;
        this.myProcessDetails$delegate = m.b(new s9.a(this) { // from class: com.google.firebase.sessions.e
            public final /* synthetic */ ProcessDataManagerImpl k;

            {
                this.k = this;
            }

            @Override // s9.a
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return ProcessDataManagerImpl.myProcessName_delegate$lambda$0(this.k);
                    default:
                        return ProcessDataManagerImpl.myProcessDetails_delegate$lambda$2(this.k);
                }
            }
        });
    }

    private final List<ProcessDetails> getAppProcessDetails() {
        return ProcessDetailsProvider.INSTANCE.getAppProcessDetails(this.appContext);
    }

    private final ProcessDetails getMyProcessDetails() {
        return (ProcessDetails) this.myProcessDetails$delegate.getValue();
    }

    private final boolean isProcessStale(ProcessDetails processDetails, ProcessData processData) {
        return s.b(getMyProcessName(), processDetails.getProcessName()) ? (processDetails.getPid() == processData.getPid() && s.b(getMyUuid(), processData.getUuid())) ? false : true : processDetails.getPid() != processData.getPid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProcessDetails myProcessDetails_delegate$lambda$2(ProcessDataManagerImpl processDataManagerImpl) {
        return ProcessDetailsProvider.INSTANCE.getMyProcessDetails(processDataManagerImpl.appContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String myProcessName_delegate$lambda$0(ProcessDataManagerImpl processDataManagerImpl) {
        return processDataManagerImpl.getMyProcessDetails().getProcessName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String myUuid_delegate$lambda$1(UuidGenerator uuidGenerator) {
        String string = uuidGenerator.next().toString();
        s.f(string, "toString(...)");
        return string;
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    public Map<String, ProcessData> generateProcessDataMap() {
        return ProcessDataManager.DefaultImpls.generateProcessDataMap(this);
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    public int getMyPid() {
        return this.myPid;
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    public String getMyProcessName() {
        return (String) this.myProcessName$delegate.getValue();
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    public String getMyUuid() {
        return (String) this.myUuid$delegate.getValue();
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    public boolean isColdStart(Map<String, ProcessData> processDataMap) {
        s.g(processDataMap, "processDataMap");
        if (this.hasGeneratedSession) {
            return false;
        }
        List<ProcessDetails> appProcessDetails = getAppProcessDetails();
        ArrayList arrayList = new ArrayList();
        for (ProcessDetails processDetails : appProcessDetails) {
            ProcessData processData = processDataMap.get(processDetails.getProcessName());
            q qVar = processData != null ? new q(processDetails, processData) : null;
            if (qVar != null) {
                arrayList.add(qVar);
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            q qVar2 = (q) obj;
            if (!isProcessStale((ProcessDetails) qVar2.f1832j, (ProcessData) qVar2.k)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    public boolean isMyProcessStale(Map<String, ProcessData> processDataMap) {
        s.g(processDataMap, "processDataMap");
        ProcessData processData = processDataMap.get(getMyProcessName());
        return (processData != null && processData.getPid() == getMyPid() && s.b(processData.getUuid(), getMyUuid())) ? false : true;
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    public void onSessionGenerated() {
        this.hasGeneratedSession = true;
    }

    @Override // com.google.firebase.sessions.ProcessDataManager
    public Map<String, ProcessData> updateProcessDataMap(Map<String, ProcessData> map) {
        if (map == null) {
            return z0.b(new q(getMyProcessName(), new ProcessData(Process.myPid(), getMyUuid())));
        }
        LinkedHashMap linkedHashMapL = a1.l(map);
        linkedHashMapL.put(getMyProcessName(), new ProcessData(Process.myPid(), getMyUuid()));
        return a1.j(linkedHashMapL);
    }
}
