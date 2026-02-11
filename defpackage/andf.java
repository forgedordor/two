package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import j$.time.Duration;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class andf implements AutoCloseable, andq {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/message/internal/OptimisticMessagePager");
    public final andq b;
    public final ancc c;
    public final fdjx d;
    public final andz e;
    public final anbb f;
    public final avad g;
    public final AtomicReference h;
    public final anej i;
    private final fcyh j;
    private final avae k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public andf(fcyh fcyhVar, avae avaeVar, anej anejVar, anbg anbgVar, arla arlaVar, andq andqVar, ancc anccVar) {
        List arrayList;
        this.j = fcyhVar;
        this.k = avaeVar;
        this.i = anejVar;
        this.b = andqVar;
        this.c = anccVar;
        fdjx fdjxVarB = fdjy.b(fcyhVar.plus(new fdmt(null)));
        this.d = fdjxVarB;
        if (arlaVar.a()) {
            BugleConversationId bugleConversationId = ((amdx) anccVar).k;
            bugleConversationId.getClass();
            if (anbgVar.a.containsKey(bugleConversationId)) {
                Object obj = anbgVar.a.get(bugleConversationId);
                obj.getClass();
                arrayList = (List) obj;
            } else {
                ArrayList arrayList2 = new ArrayList();
                anbgVar.a.put(bugleConversationId, arrayList2);
                arrayList = arrayList2;
            }
        } else {
            arrayList = new ArrayList();
        }
        this.e = new andz(arrayList, arlaVar.a() ? anbgVar.b : new Object(), arlaVar.a() ? anbgVar.c : new AtomicLong(0L), new fdap() { // from class: ancy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj2) {
                ajlt ajltVar = (ajlt) obj2;
                ajltVar.getClass();
                return this.a.c.ad(ajltVar.b(), ajltVar.o());
            }
        });
        this.f = new anbb(andqVar);
        Duration durationOfMillis = Duration.ofMillis(((Long) ames.d.e()).longValue());
        cogw cogwVar = (cogw) avaeVar.a.b();
        cogwVar.getClass();
        durationOfMillis.getClass();
        this.g = new avad(cogwVar, durationOfMillis);
        this.h = new AtomicReference(ands.a);
        auvw.k(fdjxVarB, null, null, new andb(this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajma
    public final ajly a(ajlt ajltVar) {
        ajltVar.getClass();
        andq andqVar = this.b;
        return new aneb(andqVar.a(ajltVar), this.e.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajma
    public final /* bridge */ /* synthetic */ ajly b(Integer num) {
        andz andzVar = this.e;
        num.intValue();
        return new aneb(this.b.b(num), andzVar.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajma
    public final cquc c(final ajlz ajlzVar) {
        boolean zAdd;
        final anbb anbbVar = this.f;
        synchronized (anbbVar.a) {
            zAdd = anbbVar.b.add(ajlzVar);
        }
        if (zAdd) {
            return new cquc() { // from class: anba
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.cquc
                public final void a() {
                    ajlz ajlzVar2 = ajlzVar;
                    anbb anbbVar2 = anbbVar;
                    synchronized (anbbVar2.a) {
                        anbbVar2.b.remove(ajlzVar2);
                    }
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.cquc, java.io.Closeable, java.lang.AutoCloseable
                public final /* synthetic */ void close() {
                    cqub.a(this);
                }
            };
        }
        throw new IllegalStateException("Check failed.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.AutoCloseable, defpackage.andq
    public final void close() {
        fdjy.e(this.d, null);
        this.f.close();
        ((anca) this.b).j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajma
    public final eiju d(MessageId messageId) {
        messageId.getClass();
        eiju eijuVarD = this.b.d(messageId);
        eijuVarD.getClass();
        return eijuVarD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajma
    public final eiju e(ajly ajlyVar, int i) {
        if (ajlyVar instanceof aneb) {
            return this.b.e(((aneb) ajlyVar).a, i);
        }
        throw new InvalidParameterException("wrong PagingKey type, expected VersionedPagingKey");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0068, code lost:
    
        if (r8 < (r7.a.size() / 2)) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    @Override // defpackage.ajma
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eiju f(ajly ajlyVar, int i) {
        eiju eijuVar;
        Long lValueOf;
        if (ajlyVar != null && !(ajlyVar instanceof aneb)) {
            throw new InvalidParameterException("wrong PagingKey type, expected VersionedPagingKey");
        }
        aneb anebVar = (aneb) ajlyVar;
        andu anduVar = (andu) this.h.getAndSet(andr.a);
        anduVar.getClass();
        if (anduVar instanceof andt) {
            andt andtVar = (andt) anduVar;
            eijuVar = (andtVar.b == i && anebVar == null) ? andtVar.a : null;
        }
        anaz anazVarB = this.e.b();
        if (anazVarB != null && anazVarB.a == i) {
            if (anebVar != null) {
                if (anazVarB.b >= anebVar.b) {
                    andk andkVar = anazVarB.c;
                    if (andkVar.c != 0) {
                        int iA = andkVar.a(anebVar.a);
                        if (iA >= 0) {
                        }
                    }
                }
            }
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleMapi");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/api/messaging/message/internal/OptimisticMessagePager", "loadInitial", 116, "OptimisticMessagePager.kt")).q("cache hit! returning cached paging results.");
            eiju eijuVarE = eijx.e(anazVarB.c);
            eijuVarE.getClass();
            return eijuVarE;
        }
        if (eijuVar != null) {
            ekrw ekrwVarH2 = a.h();
            ekrwVarH2.X(eksq.a, "BugleMapi");
            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/api/messaging/message/internal/OptimisticMessagePager", "loadInitial", 120, "OptimisticMessagePager.kt")).q("cache hit! Returning initial in-flight preload future.");
            return eijuVar;
        }
        ekrw ekrwVarH3 = a.h();
        ekrwVarH3.X(eksq.a, "BugleMapi");
        ekrd ekrdVar = (ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/api/messaging/message/internal/OptimisticMessagePager", "loadInitial", 125, "OptimisticMessagePager.kt");
        Integer numValueOf = anazVarB != null ? Integer.valueOf(anazVarB.a) : null;
        Long lValueOf2 = anazVarB != null ? Long.valueOf(anazVarB.b) : null;
        Integer numValueOf2 = Integer.valueOf(i);
        if (anebVar != null) {
            lValueOf = Long.valueOf(anebVar.b);
        } else {
            anebVar = null;
            lValueOf = null;
        }
        ekrdVar.J("cache miss! loading from underlying pager. cache [limit, version]: [%d, %d]. request [limit, version]: [%d, %d]", numValueOf, lValueOf2, numValueOf2, lValueOf);
        return auvw.a(fdin.b(this.d, eicg.a(fcyi.a), fdjz.a, new andc(null, this, anebVar, i)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajma
    public final eiju g(ajly ajlyVar, int i) {
        if (ajlyVar instanceof aneb) {
            return this.b.g(((aneb) ajlyVar).a, i);
        }
        throw new InvalidParameterException("wrong PagingKey type, expected VersionedPagingKey");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajma
    public final eiju h(MessageId messageId) {
        fcyi fcyiVar = fcyi.a;
        fdjz fdjzVar = fdjz.a;
        return auvw.a(fdin.b(this.d, eicg.a(fcyiVar), fdjzVar, new ande(null, this, messageId)));
    }

    @Override // defpackage.andq
    public final void k() {
    }
}
