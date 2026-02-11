package defpackage;

import android.view.View;
import androidx.preference.Preference;
import androidx.preference.SwitchPreferenceCompat;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.cloudstore.fi.FiAccountPreference;
import com.google.android.apps.messaging.cloudstore.fi.SyncPreference;
import com.google.android.material.snackbar.Snackbar;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class trj {
    public static final cqce a = cqce.g("BugleCms", "FiSettingsFragmentPeer");
    static final cczv b = cdag.h(cdag.b, "counter_when_user_entering_settings_page", false);
    public Snackbar A;
    public Snackbar B;
    public final fcsu C;
    public final fcsu D;
    private final cpmi E;
    private Snackbar F;
    public final tqs c;
    public final aurx d;
    public final eils e;
    public final ehac f;
    public final eigp g;
    public final egbf h;
    public final aijh i;
    public final egpr j;
    public final efwo k;
    public final egps l = new trh(this);
    public final egps m = new tri(this);
    public FiAccountPreference n;
    public SyncPreference o;
    public SwitchPreferenceCompat p;
    public Preference q;
    public boolean r;
    public boolean s;
    public boolean t;
    public final fcsu u;
    public final fcsu v;
    public final apqc w;
    public final apqb x;
    public final fcsu y;
    public final fcsu z;

    /* compiled from: PG */
    final class a implements egzv<egbs> {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public a() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.egzv
        public final void a(Throwable th) {
            throw new IllegalStateException("Error retrieving AccountInfo for id " + trj.this.k.a(), th);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.egzv
        public final /* bridge */ /* synthetic */ void b(Object obj) {
            egbs egbsVar = (egbs) obj;
            trj trjVar = trj.this;
            trjVar.n.M(egbsVar.d);
            trjVar.n.n(egbsVar.g);
            FiAccountPreference fiAccountPreference = trjVar.n;
            fiAccountPreference.b = egbsVar.h;
            fiAccountPreference.d();
            trjVar.n.G(true);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.egzv
        public final void hn() {
            trj trjVar = trj.this;
            trjVar.n.n(trjVar.c.Y(R.string.loading));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public trj(tqs tqsVar, aurx aurxVar, eils eilsVar, ehac ehacVar, efwo efwoVar, eigp eigpVar, egbf egbfVar, cpmi cpmiVar, aijh aijhVar, egpr egprVar, fcsu fcsuVar, apqb apqbVar, fcsu fcsuVar2, apqc apqcVar, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6) {
        this.c = tqsVar;
        this.d = aurxVar;
        this.k = efwoVar;
        this.e = eilsVar;
        this.f = ehacVar;
        this.g = eigpVar;
        this.h = egbfVar;
        this.E = cpmiVar;
        this.i = aijhVar;
        this.j = egprVar;
        this.z = fcsuVar4;
        this.u = fcsuVar;
        this.x = apqbVar;
        this.w = apqcVar;
        this.v = fcsuVar3;
        this.y = fcsuVar2;
        this.C = fcsuVar5;
        this.D = fcsuVar6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        this.j.h(egpq.b(this.E.f(this.k)), new egpo(null), this.m);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        this.j.h(egpq.b(this.E.d(this.k, 4, 1)), new egpo(null), this.m);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(boolean z) {
        this.p.G(z);
        this.n.G(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(String str) {
        View view = this.c.Q;
        view.getClass();
        Snackbar snackbar = this.F;
        if (snackbar == null) {
            Snackbar snackbarQ = Snackbar.q(view, str, -2);
            snackbarQ.n();
            this.F = snackbarQ;
        } else {
            snackbar.t(str);
        }
        this.F.i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int e(aumq aumqVar) {
        autx autxVar = (autx) this.y.b();
        aumqVar.getClass();
        if (!cpyl.a()) {
            autt auttVarB = autt.b(aumqVar.f);
            if (auttVarB == null) {
                auttVarB = autt.INITIAL_SYNC_STATUS_NOT_SET;
            }
            switch (auttVarB) {
                case INITIAL_SYNC_STATUS_NOT_SET:
                case STARTED:
                    return 3;
                case RESTORE:
                case BACKUP:
                case RESTORE_KEYS:
                case FAILED:
                case INITIAL_BACKUP_NEEDS_RETRY:
                case RESTORE_MESSAGES_COMPLETE:
                    return 1;
                case COMPLETE:
                    return 2;
                default:
                    throw new fctg();
            }
        }
        if (autxVar.b.a() && autxVar.c.a()) {
            return 3;
        }
        autt auttVarB2 = autt.b(aumqVar.f);
        if (auttVarB2 == null) {
            auttVarB2 = autt.INITIAL_SYNC_STATUS_NOT_SET;
        }
        switch (auttVarB2) {
            case INITIAL_SYNC_STATUS_NOT_SET:
            case STARTED:
                return 3;
            case RESTORE:
            case RESTORE_KEYS:
                return 4;
            case BACKUP:
            case RESTORE_MESSAGES_COMPLETE:
                return 5;
            case FAILED:
            case INITIAL_BACKUP_NEEDS_RETRY:
                return 1;
            case COMPLETE:
                return 2;
            default:
                throw new fctg();
        }
    }

    /* compiled from: PG */
    final class b implements egzv<aumq> {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public b() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.egzv
        public final /* bridge */ /* synthetic */ void b(Object obj) {
            Snackbar snackbar;
            Snackbar snackbar2;
            aumq aumqVar = (aumq) obj;
            trj trjVar = trj.this;
            boolean zM = autx.m(aumqVar);
            apqb apqbVar = trjVar.x;
            if (!apqbVar.a() && aumqVar.k && aumqVar.e && !trjVar.r && zM) {
                tqs tqsVar = trjVar.c;
                View view = tqsVar.Q;
                view.getClass();
                trjVar.r = true;
                Snackbar snackbarQ = Snackbar.q(view, tqsVar.Y(R.string.hangouts_syncing_conversations), -2);
                snackbarQ.n();
                trjVar.A = snackbarQ;
                trjVar.A.i();
                return;
            }
            if (trjVar.r && ((!zM || !aumqVar.e) && (snackbar2 = trjVar.A) != null)) {
                snackbar2.e();
                return;
            }
            if (apqbVar.a()) {
                if (!aumqVar.e || !zM) {
                    if (!trjVar.s || (snackbar = trjVar.B) == null) {
                        return;
                    }
                    snackbar.e();
                    return;
                }
                if (trjVar.s) {
                    return;
                }
                tqs tqsVar2 = trjVar.c;
                View view2 = tqsVar2.Q;
                view2.getClass();
                trjVar.s = true;
                Snackbar snackbarQ2 = Snackbar.q(view2, tqsVar2.Y(R.string.syncing_conversations), -2);
                snackbarQ2.n();
                trjVar.B = snackbarQ2;
                trjVar.B.i();
            }
        }

        @Override // defpackage.egzv
        public final /* synthetic */ void hn() {
        }

        @Override // defpackage.egzv
        public final void a(Throwable th) {
        }
    }

    /* compiled from: PG */
    final class c implements egzv<aumq> {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public c() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.egzv
        public final /* bridge */ /* synthetic */ void b(Object obj) {
            auml aumlVarB = auml.b(((aumq) obj).l);
            if (aumlVarB == null) {
                aumlVarB = auml.UNSPECIFIED_STATUS;
            }
            int iOrdinal = aumlVarB.ordinal();
            if (iOrdinal == 4) {
                trj.a.p("Feature disabled, finishing Fi Settings activity");
                einf.f(new trv(), trj.this.c);
            } else if (iOrdinal == 5) {
                trj trjVar = trj.this;
                trjVar.c(false);
                trjVar.d(trjVar.c.Y(R.string.fi_settings_opt_out_in_progress));
            } else {
                if (iOrdinal != 6) {
                    return;
                }
                trj trjVar2 = trj.this;
                trjVar2.c(true);
                trjVar2.d(trjVar2.c.Y(R.string.fi_settings_opt_out_failed));
            }
        }

        @Override // defpackage.egzv
        public final void hn() {
        }

        @Override // defpackage.egzv
        public final void a(Throwable th) {
        }
    }

    /* compiled from: PG */
    final class d implements egzv<aumq> {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public d() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.egzv
        public final void a(Throwable th) {
            trj.this.p.G(true);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
        @Override // defpackage.egzv
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final /* bridge */ /* synthetic */ void b(Object obj) {
            trj trjVar = trj.this;
            aumq aumqVar = (aumq) obj;
            trjVar.p.k(aumqVar.d);
            auml aumlVarB = auml.b(aumqVar.l);
            if (aumlVarB == null) {
                aumlVarB = auml.UNSPECIFIED_STATUS;
            }
            trjVar.p.G(!aumlVarB.equals(auml.DISABLING));
            if (cpyl.a() && aumqVar.B) {
                SyncPreference syncPreference = trjVar.o;
                int iE = trjVar.e(aumqVar);
                ausj ausjVar = aumqVar.C;
                if (ausjVar == null) {
                    ausjVar = ausj.a;
                }
                syncPreference.a = iE;
                int i = iE - 1;
                if (i == 0) {
                    syncPreference.l(R.string.fi_settings_sync_preference_title_syncing);
                } else if (i == 1) {
                    syncPreference.l(R.string.fi_settings_sync_preference_title_synced);
                } else if (i == 3) {
                    long j = ausjVar.c;
                    long j2 = ausjVar.d;
                    if (SyncPreference.ab(j2, j)) {
                        syncPreference.o(R.string.fi_settings_sync_preference_restore_in_progress, SyncPreference.k(j2, j));
                    } else {
                        syncPreference.l(R.string.fi_settings_sync_preference_title_syncing);
                    }
                } else if (i == 4) {
                    long j3 = ausjVar.e;
                    long j4 = ausjVar.f;
                    if (SyncPreference.ab(j4, j3)) {
                        syncPreference.o(R.string.fi_settings_sync_preference_backup_in_progress, SyncPreference.k(j4, j3));
                    } else {
                        syncPreference.l(R.string.fi_settings_sync_preference_title_syncing);
                    }
                }
                syncPreference.d();
            } else {
                SyncPreference syncPreference2 = trjVar.o;
                int iE2 = trjVar.e(aumqVar);
                syncPreference2.a = iE2;
                int i2 = iE2 - 1;
                if (i2 == 0) {
                    syncPreference2.l(R.string.fi_settings_sync_preference_title_syncing);
                    syncPreference2.d();
                } else {
                    if (i2 == 1) {
                        syncPreference2.l(R.string.fi_settings_sync_preference_title_synced);
                    } else if (i2 == 3 || i2 == 4) {
                    }
                    syncPreference2.d();
                }
            }
            trjVar.p.N(true);
        }

        @Override // defpackage.egzv
        public final void hn() {
        }
    }
}
