package defpackage;

import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import j$.time.Instant;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dmaf implements dlzq {
    public static final ekrg a = ekrg.c("com/google/android/libraries/compose/audio/sink/FileAudioSink");
    public final fdjx b;
    public final dlxh c;
    public final dlwq d;
    public final Optional e;
    public final dmag f;
    public final fdjc g = new fdjd();
    public final fduj h;
    public dlwv i;
    public volatile boolean j;
    public boolean k;
    public fdlr l;
    private final fcyh m;
    private fdlr n;
    private fdlr o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dmaf(fcyh fcyhVar, fdjx fdjxVar, dlxh dlxhVar, dlwq dlwqVar, Optional optional, dmag dmagVar) {
        this.m = fcyhVar;
        this.b = fdjxVar;
        this.c = dlxhVar;
        this.d = dlwqVar;
        this.e = optional;
        this.f = dmagVar;
        this.h = dmagVar.c;
        Instant.EPOCH.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        if (defpackage.fdlw.a(r6, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        dlzr dlzrVar;
        if (fcxyVar instanceof dlzr) {
            dlzrVar = (dlzr) fcxyVar;
            int i = dlzrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dlzrVar.c = i - Integer.MIN_VALUE;
            } else {
                dlzrVar = new dlzr(this, fcxyVar);
            }
        }
        Object obj = dlzrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dlzrVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            this.j = false;
            fdlr fdlrVar = this.n;
            if (fdlrVar != null) {
                dlzrVar.c = 1;
                if (fdlw.a(fdlrVar, dlzrVar) != fcylVar) {
                }
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                this.n = null;
                this.o = null;
                return fctx.a;
            }
            fctl.b(obj);
        }
        fdlr fdlrVar2 = this.o;
        if (fdlrVar2 != null) {
            dlzrVar.c = 2;
        }
        this.n = null;
        this.o = null;
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlym
    public final Object b(fcxy fcxyVar) {
        Object objA = fdin.a(this.m, new dmac(this, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dlym
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        dmad dmadVar;
        if (fcxyVar instanceof dmad) {
            dmadVar = (dmad) fcxyVar;
            int i = dmadVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dmadVar.c = i - Integer.MIN_VALUE;
            } else {
                dmadVar = new dmad(this, fcxyVar);
            }
        }
        Object obj = dmadVar.a;
        Object obj2 = fcyl.a;
        int i2 = dmadVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "HugoAudio");
            ((ekrd) ekrwVarH.h("com/google/android/libraries/compose/audio/sink/FileAudioSink", "release", 193, "FileAudioSink.kt")).t("Releasing FileAudioSink for %s", this.f.a);
            dmadVar.c = 1;
            if (a(dmadVar) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        dlwv dlwvVar = this.i;
        if (dlwvVar != null) {
            dlwvVar.h();
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlym
    public final Object d(fcxy fcxyVar) throws Throwable {
        if (!h()) {
            throw new IllegalStateException("This instance needs to be prepared prior to starting");
        }
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "HugoAudio");
        ((ekrd) ekrwVarH.h("com/google/android/libraries/compose/audio/sink/FileAudioSink", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 81, "FileAudioSink.kt")).t("Starting FileAudioSink for %s", this.f.a);
        Object objG = g(fcxyVar);
        return objG == fcyl.a ? objG : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005a, code lost:
    
        if (r7.j.a(r6, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Exception exc, fcxy fcxyVar) throws Throwable {
        dlzs dlzsVar;
        Object obj;
        if (fcxyVar instanceof dlzs) {
            dlzsVar = (dlzs) fcxyVar;
            int i = dlzsVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dlzsVar.d = i - Integer.MIN_VALUE;
            } else {
                dlzsVar = new dlzs(this, fcxyVar);
            }
        }
        Object obj2 = dlzsVar.b;
        Object obj3 = fcyl.a;
        int i2 = dlzsVar.d;
        if (i2 == 0) {
            fctl.b(obj2);
            dlzsVar.a = exc;
            dlzsVar.d = 1;
            obj = exc;
            if (a(dlzsVar) != obj3) {
            }
            return obj3;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
            return fctx.a;
        }
        Object obj4 = dlzsVar.a;
        fctl.b(obj2);
        obj = obj4;
        this.g.a((Throwable) obj);
        dmag dmagVar = this.f;
        dlzsVar.a = null;
        dlzsVar.d = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) throws Throwable {
        dlzt dlztVar;
        if (fcxyVar instanceof dlzt) {
            dlztVar = (dlzt) fcxyVar;
            int i = dlztVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dlztVar.d = i - Integer.MIN_VALUE;
            } else {
                dlztVar = new dlzt(this, fcxyVar);
            }
        }
        Object obj = dlztVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dlztVar.d;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = dlztVar.a;
            fctl.b(obj);
            return obj2;
        }
        fctl.b(obj);
        fdjd fdjdVar = new fdjd();
        fdlr fdlrVarD = fdil.d(this.b, null, null, new dlzy(this, fdjdVar, null), 3);
        dlztVar.a = fdlrVarD;
        dlztVar.d = 1;
        return fdjdVar.hJ(dlztVar) == fcylVar ? fcylVar : fdlrVarD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        dmae dmaeVar;
        dmaf dmafVar;
        if (fcxyVar instanceof dmae) {
            dmaeVar = (dmae) fcxyVar;
            int i = dmaeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dmaeVar.c = i - Integer.MIN_VALUE;
            } else {
                dmaeVar = new dmae(this, fcxyVar);
            }
        }
        Object objF = dmaeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dmaeVar.c;
        if (i2 == 0) {
            fctl.b(objF);
            if (this.n != null || this.o != null) {
                throw new IllegalStateException("FileAudioSink cannot start while previous jobs are active.");
            }
            dlwv dlwvVar = this.i;
            if (dlwvVar == null) {
                fdbq.c("encoder");
                dlwvVar = null;
            }
            dlwvVar.i();
            this.j = true;
            dmaeVar.d = this;
            dmaeVar.c = 1;
            objF = f(dmaeVar);
            if (objF == fcylVar) {
                return fcylVar;
            }
            dmafVar = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dmafVar = dmaeVar.d;
            fctl.b(objF);
        }
        dmafVar.n = (fdlr) objF;
        this.o = fdil.d(this.b, null, null, new dmab(this, null), 3);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean h() {
        return this.i != null;
    }
}
