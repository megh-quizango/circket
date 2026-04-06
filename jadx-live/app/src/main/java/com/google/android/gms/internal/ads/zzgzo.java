package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzgzo extends zzgzq {
    public static f0 zza(Object obj) {
        return obj == null ? zzgzs.zza : new zzgzs(obj);
    }

    public static f0 zzb() {
        return zzgzs.zza;
    }

    public static f0 zzc(Throwable th) {
        th.getClass();
        return new zzgzr(th);
    }

    public static f0 zzd(Callable callable, Executor executor) {
        zzhan zzhanVar = new zzhan(callable);
        executor.execute(zzhanVar);
        return zzhanVar;
    }

    public static f0 zze(Runnable runnable, Executor executor) {
        zzhan zzhanVarZze = zzhan.zze(runnable, null);
        executor.execute(zzhanVarZze);
        return zzhanVarZze;
    }

    public static f0 zzf(zzgyv zzgyvVar, Executor executor) {
        zzhan zzhanVar = new zzhan(zzgyvVar);
        executor.execute(zzhanVar);
        return zzhanVar;
    }

    public static f0 zzg(f0 f0Var, Class cls, zzgqt zzgqtVar, Executor executor) {
        int i10 = zzgyg.zzd;
        zzgyf zzgyfVar = new zzgyf(f0Var, cls, zzgqtVar);
        f0Var.addListener(zzgyfVar, zzhaf.zzd(executor, zzgyfVar));
        return zzgyfVar;
    }

    public static f0 zzh(f0 f0Var, Class cls, zzgyw zzgywVar, Executor executor) {
        int i10 = zzgyg.zzd;
        zzgye zzgyeVar = new zzgye(f0Var, cls, zzgywVar);
        f0Var.addListener(zzgyeVar, zzhaf.zzd(executor, zzgyeVar));
        return zzgyeVar;
    }

    public static f0 zzi(f0 f0Var, long j10, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        return f0Var.isDone() ? f0Var : zzhak.zze(f0Var, j10, timeUnit, scheduledExecutorService);
    }

    public static f0 zzj(f0 f0Var, zzgyw zzgywVar, Executor executor) {
        int i10 = zzgyn.zzc;
        zzgyl zzgylVar = new zzgyl(f0Var, zzgywVar);
        f0Var.addListener(zzgylVar, zzhaf.zzd(executor, zzgylVar));
        return zzgylVar;
    }

    public static f0 zzk(f0 f0Var, zzgqt zzgqtVar, Executor executor) {
        int i10 = zzgyn.zzc;
        zzgym zzgymVar = new zzgym(f0Var, zzgqtVar);
        f0Var.addListener(zzgymVar, zzhaf.zzd(executor, zzgymVar));
        return zzgymVar;
    }

    @SafeVarargs
    public static f0 zzl(f0... f0VarArr) {
        return new zzgyx(zzguf.zzr(f0VarArr), true);
    }

    public static f0 zzm(Iterable iterable) {
        return new zzgyx(zzguf.zzp(iterable), true);
    }

    public static zzgzn zzn(Iterable iterable) {
        return new zzgzn(false, zzguf.zzp(iterable), null);
    }

    @SafeVarargs
    public static zzgzn zzo(f0... f0VarArr) {
        return new zzgzn(true, zzguf.zzr(f0VarArr), null);
    }

    public static zzgzn zzp(Iterable iterable) {
        return new zzgzn(true, zzguf.zzp(iterable), null);
    }

    @SafeVarargs
    public static f0 zzq(f0... f0VarArr) {
        return new zzgyx(zzguf.zzr(f0VarArr), false);
    }

    public static void zzr(f0 f0Var, zzgzl zzgzlVar, Executor executor) {
        zzgzlVar.getClass();
        f0Var.addListener(new zzgzm(f0Var, zzgzlVar), executor);
    }

    public static Object zzs(Future future) throws ExecutionException {
        if (future.isDone()) {
            return zzhap.zza(future);
        }
        throw new IllegalStateException(zzgrt.zzd("Future was expected to be done: %s", future));
    }

    public static Object zzt(Future future) {
        try {
            return zzhap.zza(future);
        } catch (ExecutionException e) {
            if (e.getCause() instanceof Error) {
                throw new zzgze((Error) e.getCause());
            }
            throw new zzhao(e.getCause());
        }
    }
}
