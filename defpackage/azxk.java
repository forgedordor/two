package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class azxk implements azxa {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/backup/restore/conversations/impl/ConversationRefresherImpl");
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    private final dqsn e;
    private final fcyh f;
    private final fcsu g;
    private final feav h;
    private final Set i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public azxk(fcsu fcsuVar, fcsu fcsuVar2, dqsn dqsnVar, fcyh fcyhVar, fcsu fcsuVar3, fcsu fcsuVar4) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        dqsnVar.getClass();
        fcyhVar.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.e = dqsnVar;
        this.f = fcyhVar;
        this.d = fcsuVar3;
        this.g = fcsuVar4;
        this.h = new feaz();
        this.i = new LinkedHashSet();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.azxa
    public final Object a(fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.f), new azxh(null, this), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.azxa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ekgb ekgbVar, fcxy fcxyVar) {
        azxj azxjVar;
        feav feavVar;
        if (fcxyVar instanceof azxj) {
            azxjVar = (azxj) fcxyVar;
            int i = azxjVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                azxjVar.d = i - Integer.MIN_VALUE;
            } else {
                azxjVar = new azxj(this, fcxyVar);
            }
        }
        Object obj = azxjVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = azxjVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            feavVar = this.h;
            azxjVar.a = ekgbVar;
            azxjVar.e = (feaz) feavVar;
            azxjVar.d = 1;
            if (feavVar.b(azxjVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            feaz feazVar = azxjVar.e;
            Object obj2 = azxjVar.a;
            fctl.b(obj);
            feavVar = feazVar;
            ekgbVar = obj2;
        }
        try {
            final ArrayList arrayList = new ArrayList();
            for (Object obj3 : ekgbVar) {
                ConversationIdType conversationIdType = (ConversationIdType) obj3;
                if (!((arjp) this.d.b()).a() || !this.i.contains(conversationIdType)) {
                    if (((baqi) this.b.b()).k(conversationIdType)) {
                        arrayList.add(obj3);
                    }
                }
            }
            if (((arjl) this.g.b()).a()) {
                c(ekfv.a(arrayList));
            }
            if (((arjp) this.d.b()).a()) {
                this.i.addAll(arrayList);
            }
            return ekfv.a(arrayList);
        } finally {
            feavVar.d();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.azxa
    public final void c(final ekgb ekgbVar) {
        this.e.d("refreshConversationsInTransaction", new Runnable() { // from class: azxg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: E */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                ekgb ekgbVar2 = ekgbVar;
                ekqh it = ekgbVar2.iterator();
                it.getClass();
                while (true) {
                    azxk azxkVar = this;
                    if (!it.hasNext()) {
                        ((bakt) azxkVar.c.b()).Q(ekfv.f(ekgbVar2));
                        return;
                    }
                    ConversationIdType conversationIdType = (ConversationIdType) it.next();
                    ekrw ekrwVarG = azxk.a.g();
                    ekrwVarG.X(eksq.a, "BugleRestore");
                    ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/shared/datamodel/backup/restore/conversations/impl/ConversationRefresherImpl", "refreshConversationsInTransaction$lambda$6", 121, "ConversationRefresherImpl.kt")).t("Refreshing conversation [%s]", conversationIdType);
                    ((baqi) azxkVar.b.b()).c(conversationIdType, true, null);
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.azxa
    public final void d() {
        if (((arjp) this.d.b()).a()) {
            ekrw ekrwVarG = a.g();
            ekrwVarG.X(eksq.a, "BugleRestore");
            ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/shared/datamodel/backup/restore/conversations/impl/ConversationRefresherImpl", "reset", 72, "ConversationRefresherImpl.kt")).q("Resetting ConversationRefresherImpl");
            this.i.clear();
        }
    }
}
