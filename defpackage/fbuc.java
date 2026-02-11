package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fbuc extends fbor {
    public final fbuy a;
    private final fchf b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbuc(fbty fbtyVar, Context context, fbud fbudVar) {
        fbuy fbuyVar = new fbuy();
        context.getClass();
        fbuyVar.a = context;
        fbuyVar.c = fbudVar;
        this.a = fbuyVar;
        this.b = new fchf(fbtyVar, fbtyVar.d(), fbuyVar);
        h(60L, TimeUnit.SECONDS);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static fbuc t(fbty fbtyVar, Context context) {
        return new fbuc(fbtyVar, context, new fbud());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fboq, defpackage.fbqo
    public final fbqm a() {
        fchy fchyVar = this.b.e;
        fchyVar.getClass();
        this.a.b = fchyVar;
        return super.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbor, defpackage.fboq
    protected final fbqo b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: h(JLjava/util/concurrent/TimeUnit;)V */
    /* JADX DEBUG: Method merged with bridge method: p(JLjava/util/concurrent/TimeUnit;)V */
    @Override // defpackage.fbor
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public final void h(long j, TimeUnit timeUnit) {
        ejwl.m(true, "Idle timeouts are not supported when strict lifecycle management is enabled");
        super.h(j, timeUnit);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void v(Executor executor) {
        executor.getClass();
        this.a.d = executor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void w(ScheduledExecutorService scheduledExecutorService) {
        scheduledExecutorService.getClass();
        this.a.e = new fcdj(scheduledExecutorService);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void x(fbur fburVar) {
        this.a.f = fburVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void y(fbub fbubVar) {
        this.a.g = fbubVar;
    }
}
