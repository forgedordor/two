package defpackage;

import android.content.Context;
import android.telephony.PhoneNumberUtils;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.io.IOException;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cpjp {
    public static final eksp a = eksp.c("Bugle");
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final cpiz e;
    public final fcsu f;
    public final cpgf g;
    public final bxlc h;
    public final dqsn i;
    public final fcsu j;
    public final fcsu k;
    public final fdjx l;
    public final fcsu m;
    private final fcsu n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cpjp(Context context, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, cpiz cpizVar, fcsu fcsuVar5, cpgf cpgfVar, bxlc bxlcVar, fcsu fcsuVar6, dqsn dqsnVar, fcsu fcsuVar7, fcsu fcsuVar8, fdjx fdjxVar, fcsu fcsuVar9) {
        context.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        cpizVar.getClass();
        fcsuVar5.getClass();
        cpgfVar.getClass();
        bxlcVar.getClass();
        fcsuVar6.getClass();
        dqsnVar.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fdjxVar.getClass();
        fcsuVar9.getClass();
        this.b = fcsuVar2;
        this.c = fcsuVar3;
        this.d = fcsuVar4;
        this.e = cpizVar;
        this.f = fcsuVar5;
        this.g = cpgfVar;
        this.h = bxlcVar;
        this.n = fcsuVar6;
        this.i = dqsnVar;
        this.j = fcsuVar7;
        this.k = fcsuVar8;
        this.l = fdjxVar;
        this.m = fcsuVar9;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static final Boolean g(String str) throws IOException {
        eieu eieuVarA = eiiy.a("DestinationBlocker#isBlockedDestinationInBugleDb");
        try {
            String[] strArr = ParticipantsTable.a;
            bsbx bsbxVar = new bsbx();
            bsbxVar.r(str);
            Pattern pattern = cssr.a;
            if (!TextUtils.isEmpty(str) && ((pattern != null && pattern.matcher(str).find()) || PhoneNumberUtils.isGlobalPhoneNumber(str))) {
                bsbx bsbxVar2 = new bsbx();
                bsbxVar2.ar(new dqxl("PHONE_NUMBERS_EQUAL($V, $V, 0)", new Object[]{ParticipantsTable.c.f, str}));
                bsbx bsbxVar3 = new bsbx();
                bsbxVar3.aq(bsbxVar, bsbxVar2);
                bsbxVar = bsbxVar3;
            }
            bsbxVar.v(-2);
            bsbo bsboVarE = ParticipantsTable.e();
            bsboVarE.A("+isBlockedDestinationInBugleDb");
            bsboVarE.e(new Function() { // from class: cpja
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    brzh brzhVar = (brzh) obj;
                    eksp ekspVar = cpjp.a;
                    return new brzi[]{brzhVar.v, brzhVar.f, brzhVar.h, brzhVar.z};
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            bsboVarE.g(bsbxVar);
            dqqj dqqjVarP = bsboVarE.b().p();
            try {
                brzj brzjVar = (brzj) dqqjVarP;
                if (brzjVar.getCount() == 0) {
                    fczl.a(dqqjVarP, null);
                    fczl.a(eieuVarA, null);
                    return null;
                }
                while (brzjVar.moveToNext()) {
                    if (brzjVar.r()) {
                        fczl.a(dqqjVarP, null);
                        fczl.a(eieuVarA, null);
                        return true;
                    }
                }
                fczl.a(dqqjVarP, null);
                fczl.a(eieuVarA, null);
                return false;
            } finally {
            }
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(String str) {
        auvh.h(((cden) this.n.b()).b(new IllegalArgumentException(a.a(str, "Destination input to DestinationBlocker#", " is null or empty"))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ParticipantsTable.BindData a(String str) {
        return ((bbca) this.c.b()).d(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cpjr b(final cpin cpinVar) {
        ecem.b();
        final cpjq cpjqVar = (cpjq) cpjr.a.createBuilder();
        cpjqVar.copyOnWrite();
        cpjr cpjrVar = (cpjr) cpjqVar.instance;
        cpjrVar.b |= 1;
        cpjrVar.c = cpinVar.b;
        cpjqVar.copyOnWrite();
        cpjr cpjrVar2 = (cpjr) cpjqVar.instance;
        cpjrVar2.b |= 8;
        cpjrVar2.f = cpinVar.c;
        cpjqVar.copyOnWrite();
        cpjr cpjrVar3 = (cpjr) cpjqVar.instance;
        cpjrVar3.b |= 16;
        cpjrVar3.g = cpinVar.d;
        int iA = eofq.a(cpinVar.h);
        cpjqVar.copyOnWrite();
        cpjr cpjrVar4 = (cpjr) cpjqVar.instance;
        cpjrVar4.b |= 32;
        cpjrVar4.h = iA;
        return (cpjr) this.i.c("DestinationBlocker#updateBlockStatus", new ejxr() { // from class: cpjh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
            /* JADX WARN: Removed duplicated region for block: B:56:0x013d  */
            @Override // defpackage.ejxr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object get() throws IOException {
                final cpin cpinVar2 = cpinVar;
                cryl crylVar = cpinVar2.e;
                final cpjp cpjpVar = this;
                final ParticipantsTable.BindData bindDataA = crylVar == null ? cpjpVar.a(cpinVar2.b) : null;
                ecem.b();
                final String str = cpinVar2.b;
                Boolean boolG = cpjp.g(str);
                boolean zBooleanValue = boolG != null ? boolG.booleanValue() : false;
                final boolean z = cpinVar2.a;
                boolean z2 = cpinVar2.d;
                ecem.b();
                eieu eieuVarA = eiiy.a("DestinationBlocker#updateBlockLists");
                try {
                    ecem.b();
                    ecem.b();
                    bsbs bsbsVarF = ParticipantsTable.f();
                    bsbsVarF.ap("updateBugleDbBlockList");
                    bsbsVarF.al();
                    bsbsVarF.f(z);
                    bsbsVarF.U(new Function() { // from class: cpjn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            bsbx bsbxVar = (bsbx) obj;
                            eksp ekspVar = cpjp.a;
                            bsbxVar.r(str);
                            bsbxVar.v(-2);
                            return bsbxVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    final int iE = bsbsVarF.b().e();
                    dqsn dqsnVar = cpjpVar.i;
                    dqsnVar.g(new dqsm() { // from class: cpjb
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.dqsm
                        public final eieu a() {
                            eksp ekspVar = cpjp.a;
                            return eiiy.a("DestinationBlocker::updateBugleDbBlockList::runAfterCommit");
                        }
                    }, null, new Runnable() { // from class: cpjc
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            cpjp cpjpVar2 = cpjpVar;
                            bbca bbcaVar = (bbca) cpjpVar2.c.b();
                            int i = iE;
                            bbcaVar.p(i, i != 1 ? "Failed to update participants' block." : "Successfully updated participants' block");
                            ParticipantsTable.BindData bindDataA2 = cpjpVar2.a(str);
                            if (bindDataA2 != null) {
                                ((bakt) cpjpVar2.d.b()).R(bindDataA2.R());
                            }
                        }
                    });
                    if (!z2) {
                        dqsnVar.g(new dqsm() { // from class: cpjf
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.dqsm
                            public final eieu a() {
                                eksp ekspVar = cpjp.a;
                                return eiiy.a("DestinationBlocker::updateBlockLists::runAfterCommit");
                            }
                        }, null, new Runnable() { // from class: cpjg
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.lang.Runnable
                            public final void run() {
                                cpjp cpjpVar2 = cpjpVar;
                                auvw.k(cpjpVar2.l, null, null, new cpjo(cpjpVar2, str, z, null), 3);
                            }
                        });
                    }
                    cpjq cpjqVar2 = cpjqVar;
                    fczl.a(eieuVarA, null);
                    if (iE == 1) {
                        cpjqVar2.copyOnWrite();
                        cpjr cpjrVar5 = (cpjr) cpjqVar2.instance;
                        cpjr cpjrVar6 = cpjr.a;
                        cpjrVar5.b |= 2;
                        cpjrVar5.d = zBooleanValue;
                    }
                    if ((((cpjr) cpjqVar2.instance).b & 2) == 0) {
                        return null;
                    }
                    if (bindDataA != null && cpinVar2.a) {
                        Optional optional = (Optional) cpjpVar.m.b();
                        final fdap fdapVar = new fdap() { // from class: cpjd
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj) {
                                chrj chrjVar = (chrj) obj;
                                eksp ekspVar = cpjp.a;
                                chrjVar.getClass();
                                chrjVar.c(bindDataA);
                                return fctx.a;
                            }
                        };
                        optional.ifPresent(new Consumer() { // from class: cpje
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj) {
                                eksp ekspVar = cpjp.a;
                                fdapVar.invoke(obj);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                    }
                    avpc avpcVar = (avpc) cpjpVar.b.b();
                    String str2 = cpinVar2.b;
                    final ConversationIdType conversationIdType = (ConversationIdType) avpcVar.o(str2).orElseGet(new Supplier() { // from class: cpji
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            eksp ekspVar = cpjp.a;
                            return barn.a;
                        }
                    });
                    if (conversationIdType.b()) {
                        return (cpjr) cpjqVar2.build();
                    }
                    final bvdk bvdkVarS = ((bakt) cpjpVar.d.b()).s(conversationIdType);
                    conversationIdType.getClass();
                    ecem.b();
                    if (cpinVar2.c && cpinVar2.h == 3) {
                        dqsn dqsnVar2 = cpjpVar.i;
                        if (!dqsnVar2.i()) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        bvdk bvdkVar = bvdk.SPAM_FOLDER;
                        if (bvdkVarS != bvdkVar || cpinVar2.f) {
                            if (cpinVar2.f) {
                                bvdkVar = cpinVar2.g;
                                if (bvdkVar != null) {
                                }
                            } else {
                                boolean z3 = cpinVar2.a;
                                if (z3 || bvdkVarS == bvdk.BLOCKED_FOLDER) {
                                    ParticipantsTable.BindData bindDataD = ((bbca) cpjpVar.c.b()).d(str2);
                                    if (bindDataD == null || !bindDataD.aa() || !csdm.a(bindDataD.o()).e()) {
                                        bvdkVar = z3 ? bvdk.BLOCKED_FOLDER : bvdk.UNARCHIVED;
                                    }
                                }
                            }
                            if (bvdkVar != bvdkVarS && cpjpVar.g.a(conversationIdType, bvdkVar, elka.CONVERSATION_FROM_UNBLOCK_ACTION)) {
                                dqsnVar2.g(new dqsm() { // from class: cpjl
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.dqsm
                                    public final eieu a() {
                                        eksp ekspVar = cpjp.a;
                                        return eiiy.a("DestinationBlocker::notifyParticipantsChanged1::runAfterCommit");
                                    }
                                }, null, new Runnable() { // from class: cpjm
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        cpjpVar.h.n(conversationIdType);
                                    }
                                });
                                if (bvdkVarS != null) {
                                    cpjqVar2.copyOnWrite();
                                    cpjr cpjrVar7 = (cpjr) cpjqVar2.instance;
                                    cpjrVar7.b |= 4;
                                    cpjrVar7.e = bvdkVarS.h;
                                } else if (cpinVar2.a) {
                                    int i = bvdk.UNARCHIVED.h;
                                    cpjqVar2.copyOnWrite();
                                    cpjr cpjrVar8 = (cpjr) cpjqVar2.instance;
                                    cpjrVar8.b |= 4;
                                    cpjrVar8.e = i;
                                } else {
                                    int i2 = bvdk.BLOCKED_FOLDER.h;
                                    cpjqVar2.copyOnWrite();
                                    cpjr cpjrVar9 = (cpjr) cpjqVar2.instance;
                                    cpjrVar9.b |= 4;
                                    cpjrVar9.e = i2;
                                }
                            }
                        }
                    }
                    cpjpVar.i.g(new dqsm() { // from class: cpjj
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.dqsm
                        public final eieu a() {
                            eksp ekspVar = cpjp.a;
                            return eiiy.a("DestinationBlocker#updateBlockStatus#runAfterCommit");
                        }
                    }, null, new Runnable() { // from class: cpjk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            cpin cpinVar3 = cpinVar2;
                            eofr eofrVar = cpinVar3.a ? eofr.BLOCKED : eofr.UNBLOCKED;
                            ConversationIdType conversationIdType2 = conversationIdType;
                            cpjp cpjpVar2 = cpjpVar;
                            cryl crylVar2 = cpinVar3.e;
                            if (crylVar2 != null) {
                                ((cryo) cpjpVar2.j.b()).c(conversationIdType2, csof.b(conversationIdType2), crylVar2, eofrVar, cpinVar3.h, cpinVar3.i, cpinVar3.j);
                            } else {
                                ((cryo) cpjpVar2.j.b()).b(conversationIdType2, bindDataA, bvdkVarS, eofrVar, cpinVar3.h, cpinVar3.i, cpinVar3.j);
                            }
                        }
                    });
                    return (cpjr) cpjqVar2.build();
                } finally {
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final String c(String str) throws IOException {
        eieu eieuVarA = eiiy.a("DestinationBlocker#getDestinationForBlockCheck");
        try {
            ParticipantsTable.BindData bindDataC = ((bbca) this.c.b()).c(str);
            if (bindDataC != null) {
                String strO = bindDataC.O();
                if (!TextUtils.isEmpty(strO)) {
                    fczl.a(eieuVarA, null);
                    return strO;
                }
                auvh.h(((cden) this.n.b()).b(new IllegalArgumentException("Destination is Rbm but has no empty destination")));
            }
            fczl.a(eieuVarA, null);
            return str;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d(alqm alqmVar) {
        return e(alqmVar.m(true));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e(String str) throws IOException {
        ecem.b();
        if (str == null || str.length() == 0) {
            h("isBlockedInBugleFallbackToTelephony");
            return false;
        }
        Boolean boolG = g(str);
        return boolG != null ? boolG.booleanValue() : f(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final boolean f(String str) throws IOException {
        ecem.b();
        if (str.length() == 0) {
            h("isBlockedInTelephony");
            return false;
        }
        eieu eieuVarA = eiiy.a("DestinationBlocker#isBlocked");
        try {
            if (this.e.e()) {
                Optional optionalA = ((cpio) this.f.b()).a(c(str));
                if (optionalA.isPresent()) {
                    boolean zBooleanValue = ((Boolean) optionalA.get()).booleanValue();
                    fczl.a(eieuVarA, null);
                    return zBooleanValue;
                }
            }
            Boolean boolG = g(str);
            boolean zBooleanValue2 = boolG != null ? boolG.booleanValue() : false;
            fczl.a(eieuVarA, null);
            return zBooleanValue2;
        } finally {
        }
    }
}
