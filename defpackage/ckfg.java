package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.io.IOException;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ckfg implements bayb {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/rcsedit/transport/EditOnRcsMessageReceivedListener");
    public Instant a;
    private final fdjx c;
    private final fcyh d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final aqau h;
    private boolean i;
    private basd j;
    private Instant k;
    private ckez l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ckfg(fdjx fdjxVar, fcyh fcyhVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, aqau aqauVar) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.c = fdjxVar;
        this.d = fcyhVar;
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.h = aqauVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v10, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
    
        if (r4 != r3) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00af, code lost:
    
        if (r1 != r3) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b1, code lost:
    
        return r3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        ckfe ckfeVar;
        MessageCoreData messageCoreData2;
        Duration duration;
        String strAB;
        Object objA;
        Object objA2;
        if (fcxyVar instanceof ckfe) {
            ckfeVar = (ckfe) fcxyVar;
            int i = ckfeVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ckfeVar.d = i - Integer.MIN_VALUE;
            } else {
                ckfeVar = new ckfe(this, fcxyVar);
            }
        }
        Object obj = ckfeVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ckfeVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            basd basdVar = this.j;
            if (basdVar == null || (strAB = messageCoreData.aB()) == null) {
                messageCoreData2 = messageCoreData;
                duration = null;
                ckdn ckdnVar = (ckdn) this.f.b();
                long jT = messageCoreData2.t();
                ckez ckezVar = this.l;
                MessageIdType messageIdType = ckezVar == null ? ckezVar.a : null;
                if (duration == null) {
                    duration = Duration.ZERO;
                }
                Duration duration2 = duration;
                duration2.getClass();
                ckdv ckdvVar = new ckdv(jT, messageIdType, duration2, this.j, ckfj.b(messageCoreData2), ckfj.a(messageCoreData2));
                ckfeVar.a = null;
                ckfeVar.d = 2;
                objA2 = fdin.a(eicg.a(ckdnVar.b), new ckdm(null, ckdnVar, ckdvVar), ckfeVar);
                if (objA2 != fcylVar) {
                    objA2 = fctx.a;
                }
            } else {
                fcyh fcyhVarA = eicg.a(this.d);
                ckff ckffVar = new ckff(null, basdVar, strAB, this);
                messageCoreData2 = messageCoreData;
                ckfeVar.a = messageCoreData2;
                ckfeVar.d = 1;
                objA = fdin.a(fcyhVarA, ckffVar, ckfeVar);
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return fctx.a;
            }
            Object obj2 = ckfeVar.a;
            fctl.b(obj);
            objA = obj;
            messageCoreData2 = obj2;
        }
        duration = (Duration) objA;
        ckdn ckdnVar2 = (ckdn) this.f.b();
        long jT2 = messageCoreData2.t();
        ckez ckezVar2 = this.l;
        if (ckezVar2 == null) {
        }
        if (duration == null) {
        }
        Duration duration22 = duration;
        duration22.getClass();
        ckdv ckdvVar2 = new ckdv(jT2, messageIdType, duration22, this.j, ckfj.b(messageCoreData2), ckfj.a(messageCoreData2));
        ckfeVar.a = null;
        ckfeVar.d = 2;
        objA2 = fdin.a(eicg.a(ckdnVar2.b), new ckdm(null, ckdnVar2, ckdvVar2), ckfeVar);
        if (objA2 != fcylVar) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayb
    public final void d(MessageCoreData messageCoreData) {
        messageCoreData.getClass();
        if (((Boolean) this.g.b()).booleanValue()) {
            if (this.j == null && this.k == null) {
                return;
            }
            auvw.k(this.c, null, null, new ckfd(this, messageCoreData, null), 3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.bayb
    public final void e(MessageCoreData messageCoreData) throws IOException {
        basd basdVarC;
        boolean zIsBefore;
        messageCoreData.getClass();
        if (!((Boolean) this.g.b()).booleanValue()) {
            return;
        }
        eieu eieuVarH = eiiy.h("EditOnRcsMessageReceivedListener#beforeMessageInserted");
        try {
            String strAB = messageCoreData.aB();
            if (strAB == null) {
                fczl.a(eieuVarH, null);
                return;
            }
            eyga eygaVarAc = messageCoreData.ac();
            boolean z = true;
            if (eygaVarAc != null) {
                basdVarC = ckfj.c(eygaVarAc);
                if (true != basdVarC.k()) {
                    basdVarC = null;
                }
                if (basdVarC == null) {
                    Optional optionalA = civb.a(eygaVarAc, civa.RCS_EDIT_NAMESPACE, "Edited-Message-Id");
                    final ckfi ckfiVar = ckfi.a;
                    Optional map = optionalA.map(new Function() { // from class: ckfh
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return ckfiVar.invoke(obj);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    map.getClass();
                    basdVarC = (basd) fdct.b(map);
                }
            } else {
                basdVarC = null;
            }
            this.j = basdVarC;
            Instant instantOfEpochMilli = ckfj.a(messageCoreData) ? Instant.ofEpochMilli(messageCoreData.r()) : ckfj.b(messageCoreData);
            this.k = instantOfEpochMilli;
            if (this.j != null && instantOfEpochMilli != null) {
                this.i = true;
                basd basdVar = this.j;
                basdVar.getClass();
                ckez ckezVarC = ckfa.c(basdVar, strAB);
                this.l = ckezVarC;
                zIsBefore = ckezVarC != null ? ckezVarC.b.isBefore(this.k) : true;
            } else {
                if (!((eoth) ((apkh) this.h).a.b()).a("bugle.handle_out_of_order_edits")) {
                    fczl.a(eieuVarH, null);
                    return;
                }
                fcsu fcsuVar = this.e;
                final basd basdVarF = messageCoreData.F();
                basdVarF.getClass();
                String[] strArr = bqfo.a;
                bqfj bqfjVar = new bqfj(bqfo.a);
                bqfjVar.A("wasPotentiallyEdited");
                bqfjVar.f(new Function() { // from class: ckeo
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((bqeu) obj).c;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                bqfjVar.g(new Function() { // from class: ckep
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        bqfn bqfnVar = (bqfn) obj;
                        bqfnVar.b(basdVarF);
                        return bqfnVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                bqfjVar.y(1);
                if (!bqfjVar.b().U()) {
                    fczl.a(eieuVarH, null);
                    return;
                }
                basd basdVarF2 = messageCoreData.F();
                basdVarF2.getClass();
                ckez ckezVarC2 = ckfa.c(basdVarF2, strAB);
                this.l = ckezVarC2;
                if (ckezVarC2 == null) {
                    fczl.a(eieuVarH, null);
                    return;
                }
                this.i = true;
                this.j = messageCoreData.F();
                this.k = Instant.ofEpochMilli(-1L);
                zIsBefore = false;
            }
            ekrw ekrwVarH = b.h();
            ekrwVarH.X(eksq.a, "BugleRcsEdits");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrz ekrzVar = ckfb.a;
            ekrdVar.X(ckfb.c, this.j);
            ekrdVar.X(ckfb.d, this.k);
            ekrz ekrzVar2 = ckfb.e;
            ckez ckezVar = this.l;
            ekrdVar.X(ekrzVar2, ckezVar != null ? ckezVar.a : null);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/rcsedit/transport/EditOnRcsMessageReceivedListener", "beforeMessageInserted", 109, "EditOnRcsMessageReceivedListener.kt")).t("Preparing incoming edit: isNewMessageVisible = %s.", Boolean.valueOf(zIsBefore));
            messageCoreData.bx(!zIsBefore);
            this.a = Instant.ofEpochMilli(messageCoreData.o());
            basd basdVar2 = this.j;
            basdVar2.getClass();
            Instant instantB = ckfa.b(basdVar2, strAB);
            if (instantB != null) {
                messageCoreData.bL(instantB.toEpochMilli());
            }
            if (zIsBefore && instantB == null) {
                z = false;
            }
            messageCoreData.bz(z);
            fczl.a(eieuVarH, null);
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.bayb
    public final void k(MessageCoreData messageCoreData) throws IOException {
        messageCoreData.getClass();
        if (!((Boolean) this.g.b()).booleanValue()) {
            return;
        }
        eieu eieuVarH = eiiy.h("EditOnRcsMessageReceivedListener#onInsertedInTransaction");
        try {
            if (!this.i) {
                fczl.a(eieuVarH, null);
                return;
            }
            ckfa ckfaVar = (ckfa) this.e.b();
            ConversationIdType conversationIdTypeA = messageCoreData.A();
            conversationIdTypeA.getClass();
            MessageIdType messageIdTypeC = messageCoreData.C();
            messageIdTypeC.getClass();
            String strAB = messageCoreData.aB();
            strAB.getClass();
            basd basdVar = this.j;
            basdVar.getClass();
            Instant instant = this.k;
            instant.getClass();
            Instant instant2 = this.a;
            instant2.getClass();
            ckfaVar.a(conversationIdTypeA, messageIdTypeC, strAB, basdVar, instant, instant2, this.l);
            fczl.a(eieuVarH, null);
            ekrw ekrwVarH = b.h();
            ekrwVarH.X(eksq.a, "BugleRcsEdits");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrz ekrzVar = ckfb.a;
            ekrdVar.X(ckfb.a, messageCoreData.C());
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/rcsedit/transport/EditOnRcsMessageReceivedListener", "onInsertedInTransaction", 160, "EditOnRcsMessageReceivedListener.kt")).q("Processed incoming edit.");
        } finally {
        }
    }

    @Override // defpackage.bayb
    public final /* synthetic */ void g(MessageCoreData messageCoreData) {
    }
}
