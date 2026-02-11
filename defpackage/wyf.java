package defpackage;

import android.content.Context;
import androidx.car.app.hardware.info.EnergyProfile;
import com.google.android.apps.messaging.R;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wyf implements wxl, vwi {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/scheduledsend/ScheduledSendUiAdapterImpl");
    public final Context b;
    public final fdjx c;
    public final wre d;
    public final aihi e;
    public final fcsu f;
    private final wwy g;
    private final ahax h;
    private final afzc i;
    private final cogw j;
    private final wmp k;
    private final crma l;
    private final aaft m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wyf(Context context, fdjx fdjxVar, wre wreVar, aihi aihiVar, wwy wwyVar, ahax ahaxVar, afzc afzcVar, cogw cogwVar, wmp wmpVar, crma crmaVar, aaft aaftVar, fcsu fcsuVar) {
        context.getClass();
        fdjxVar.getClass();
        wreVar.getClass();
        aihiVar.getClass();
        ahaxVar.getClass();
        afzcVar.getClass();
        cogwVar.getClass();
        crmaVar.getClass();
        aaftVar.getClass();
        fcsuVar.getClass();
        this.b = context;
        this.c = fdjxVar;
        this.d = wreVar;
        this.e = aihiVar;
        this.g = wwyVar;
        this.h = ahaxVar;
        this.i = afzcVar;
        this.j = cogwVar;
        this.k = wmpVar;
        this.l = crmaVar;
        this.m = aaftVar;
        this.f = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fctx d() {
        ekrw ekrwVarE = a.e();
        ekrwVarE.X(eksq.a, "BugleComposeRow2");
        ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/scheduledsend/ScheduledSendUiAdapterImpl", "showScheduledSendDialog$lambda$2", 94, "ScheduledSendUiAdapterImpl.kt")).q("Dismissed scheduled send dialog");
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vwi
    public final boolean a() {
        fdvc fdvcVar = this.d.a;
        if (((vvw) fdvcVar.c()).e != null) {
            this.k.i();
            return false;
        }
        if (((Boolean) this.f.b()).booleanValue() && ((vvw) fdvcVar.c()).f != null) {
            this.k.g();
            return false;
        }
        ekrw ekrwVarE = a.e();
        ekrwVarE.X(eksq.a, "BugleComposeRow2");
        ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/scheduledsend/ScheduledSendUiAdapterImpl", "showScheduledSendDialog", 91, "ScheduledSendUiAdapterImpl.kt")).q("Opening scheduled send dialog");
        this.g.a(new fdae() { // from class: wxn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return wyf.d();
            }
        }, new fdap() { // from class: wxo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                Instant instant = (Instant) obj;
                instant.getClass();
                wyf wyfVar = this.a;
                auvw.k(wyfVar.c, null, null, new wye(wyfVar, instant, null), 3);
                return fctx.a;
            }
        });
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wxl
    public final fdvc b() {
        return fdtg.b(new wxx(fdqq.a(new wxu(this.d.a)), this), this.c, fdur.b, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0102, code lost:
    
        if (c(r13, r0) == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x013e, code lost:
    
        if (r13.a(r5, r0) == r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(final Instant instant, fcxy fcxyVar) throws Throwable {
        wxy wxyVar;
        if (fcxyVar instanceof wxy) {
            wxyVar = (wxy) fcxyVar;
            int i = wxyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wxyVar.c = i - Integer.MIN_VALUE;
            } else {
                wxyVar = new wxy(this, fcxyVar);
            }
        }
        Object objM = wxyVar.a;
        Object obj = fcyl.a;
        int i2 = wxyVar.c;
        if (i2 == 0) {
            fctl.b(objM);
            if (instant.isBefore(this.j.f())) {
                ekrw ekrwVarF = a.f();
                ekrwVarF.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarF.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/scheduledsend/ScheduledSendUiAdapterImpl", "onDateTimeSelected", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "ScheduledSendUiAdapterImpl.kt")).t("Selected scheduled date/time is before now: %s", instant);
                this.k.h();
                return fctx.a;
            }
            if (this.l.o()) {
                ekrw ekrwVarE = a.e();
                ekrwVarE.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/scheduledsend/ScheduledSendUiAdapterImpl", "onDateTimeSelected", 127, "ScheduledSendUiAdapterImpl.kt")).t("Selected scheduled date/time: %s", instant);
                final fdce fdceVar = new fdce();
                final fdce fdceVar2 = new fdce();
                this.d.c(new fdap() { // from class: wxm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        vvw vvwVar = (vvw) obj2;
                        vvwVar.getClass();
                        boolean zBooleanValue = ((Boolean) this.a.f.b()).booleanValue();
                        fdce fdceVar3 = fdceVar;
                        Instant instant2 = instant;
                        if (!zBooleanValue) {
                            if (vvwVar.e == null) {
                                return vvw.c(vvwVar, null, null, null, false, null, instant2, false, 0, null, 1983);
                            }
                            fdceVar3.a = true;
                            return vvwVar;
                        }
                        if (vvwVar.e != null) {
                            fdceVar3.a = true;
                            return vvwVar;
                        }
                        if (vvwVar.f == null) {
                            return vvw.c(vvwVar, null, null, null, false, null, instant2, false, 0, null, 1983);
                        }
                        fdceVar2.a = true;
                        return vvwVar;
                    }
                });
                if (fdceVar.a) {
                    this.k.i();
                }
                if (fdceVar2.a) {
                    this.k.g();
                }
                return fctx.a;
            }
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/scheduledsend/ScheduledSendUiAdapterImpl", "onDateTimeSelected", 107, "ScheduledSendUiAdapterImpl.kt")).q("Scheduled send alarm permission not granted yet");
            wxyVar.d = instant;
            wxyVar.c = 1;
            fdiu fdiuVar = new fdiu(fcym.c(wxyVar), 1);
            fdiuVar.B();
            this.h.d(true, new wyd(fdiuVar, this));
            objM = fdiuVar.m();
            if (objM != obj) {
                if (((Boolean) objM).booleanValue()) {
                }
            }
            return obj;
        }
        if (i2 == 1) {
            instant = wxyVar.d;
            fctl.b(objM);
            if (((Boolean) objM).booleanValue()) {
                ekrw ekrwVarH2 = a.h();
                ekrwVarH2.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/scheduledsend/ScheduledSendUiAdapterImpl", "onDateTimeSelected", 117, "ScheduledSendUiAdapterImpl.kt")).q("Scheduled send alarm permission not granted");
                aaft aaftVar = this.m;
                String string = this.b.getString(R.string.request_exact_alarm_permission);
                string.getClass();
                aafw aafwVar = new aafw(string, null, true, 0, null, 117);
                wxyVar.d = null;
                wxyVar.c = 4;
            } else {
                afzc afzcVar = this.i;
                agff agffVar = new agff(crmc.SCHEDULED_SEND_PERMISSIONS);
                wxyVar.d = instant;
                wxyVar.c = 2;
                objM = afzcVar.f(agffVar, wxyVar);
                if (objM != obj) {
                    if (((Boolean) objM).booleanValue()) {
                    }
                    ekrw ekrwVarH22 = a.h();
                    ekrwVarH22.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarH22.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/scheduledsend/ScheduledSendUiAdapterImpl", "onDateTimeSelected", 117, "ScheduledSendUiAdapterImpl.kt")).q("Scheduled send alarm permission not granted");
                    aaft aaftVar2 = this.m;
                    String string2 = this.b.getString(R.string.request_exact_alarm_permission);
                    string2.getClass();
                    aafw aafwVar2 = new aafw(string2, null, true, 0, null, 117);
                    wxyVar.d = null;
                    wxyVar.c = 4;
                }
            }
            return obj;
        }
        if (i2 != 2) {
            if (i2 != 3 && i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objM);
            return fctx.a;
        }
        instant = wxyVar.d;
        fctl.b(objM);
        if (((Boolean) objM).booleanValue()) {
            ekrw ekrwVarH3 = a.h();
            ekrwVarH3.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/scheduledsend/ScheduledSendUiAdapterImpl", "onDateTimeSelected", 111, "ScheduledSendUiAdapterImpl.kt")).q("Scheduled send alarm permission granted");
            wxyVar.d = null;
            wxyVar.c = 3;
        }
        ekrw ekrwVarH222 = a.h();
        ekrwVarH222.X(eksq.a, "BugleComposeRow2");
        ((ekrd) ekrwVarH222.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/scheduledsend/ScheduledSendUiAdapterImpl", "onDateTimeSelected", 117, "ScheduledSendUiAdapterImpl.kt")).q("Scheduled send alarm permission not granted");
        aaft aaftVar22 = this.m;
        String string22 = this.b.getString(R.string.request_exact_alarm_permission);
        string22.getClass();
        aafw aafwVar22 = new aafw(string22, null, true, 0, null, 117);
        wxyVar.d = null;
        wxyVar.c = 4;
    }
}
