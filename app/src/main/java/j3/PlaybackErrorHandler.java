/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】播放失败原因处理与提示
 * 【判断依据】界面文案 "歌曲" "》播放失败："
 * 【重命名】j3.C0872s → j3.PlaybackErrorHandler（语义推断，非原始命名）
 */
package j3;

import N3.AbstractC0419y;
import Q3.F;
import Q3.T;
import com.liuli.music.data.Song;
import u1.G;
import u1.P;
import u1.V;
import u1.g0;

/* renamed from: j3.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class PlaybackErrorHandler implements V {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ x f10465n;

    public PlaybackErrorHandler(x xVar) {
        this.f10465n = xVar;
    }

    @Override // u1.V
    public final void A(int i5) {
        x xVar = this.f10465n;
        T t4 = xVar.f10504p;
        Boolean valueOf = Boolean.valueOf(i5 == 2);
        t4.getClass();
        t4.m(null, valueOf);
        if (i5 == 3) {
            Long valueOf2 = Long.valueOf(m4.d.l(xVar.f10490b.f10389f.o0()));
            T t5 = xVar.f10506r;
            t5.getClass();
            t5.m(null, valueOf2);
            xVar.f10486E = 0;
        }
    }

    @Override // u1.V
    public final void C(int i5, G g5) {
        x xVar = this.f10465n;
        xVar.p();
        Song song = (Song) xVar.f10496h.getValue();
        if (song == null) {
            return;
        }
        U3.e eVar = N3.G.f6020a;
        AbstractC0419y.s(xVar.f10495g, U3.d.f7299p, null, new t(song, xVar, false, null), 2);
        PlaybackQueue c0850a = xVar.f10490b;
        if (c0850a.f10389f.O()) {
            x.a(xVar);
        }
        xVar.f10493e.load(song);
        int skipIntroSec = xVar.f10492d.getValue().getSkipIntroSec();
        boolean z4 = i5 == 1 || i5 == 2;
        if (skipIntroSec > 0 && z4) {
            c0850a.f10389f.V0(skipIntroSec * 1000, 5);
        }
        if (((Boolean) xVar.f10514z.getValue()).booleanValue() && i5 == 1) {
            c0850a.f10389f.h();
            xVar.e();
        }
        x.b(xVar);
    }

    @Override // u1.V
    public final void W(boolean z4) {
        x xVar = this.f10465n;
        T t4 = xVar.f10502n;
        Boolean valueOf = Boolean.valueOf(z4);
        t4.getClass();
        t4.m(null, valueOf);
        if (z4) {
            x.a(xVar);
        }
    }

    @Override // u1.V
    public final void x(P p4) {
        String str;
        String str2;
        String str3;
        C3.l.f(p4, "error");
        x xVar = this.f10465n;
        Song song = (Song) xVar.f10496h.getValue();
        if (song != null) {
            xVar.f10494f.invalidate(song);
        }
        F f5 = xVar.f10482A;
        if (song == null || (str = song.getTitle()) == null) {
            str = "歌曲";
        }
        Throwable cause = p4.getCause();
        if (cause == null || (str3 = cause.getMessage()) == null) {
            int i5 = p4.f15086n;
            if (i5 == -100) {
                str2 = "ERROR_CODE_DISCONNECTED";
            } else if (i5 == -6) {
                str2 = "ERROR_CODE_NOT_SUPPORTED";
            } else if (i5 == -4) {
                str2 = "ERROR_CODE_PERMISSION_DENIED";
            } else if (i5 == -3) {
                str2 = "ERROR_CODE_BAD_VALUE";
            } else if (i5 == -2) {
                str2 = "ERROR_CODE_INVALID_STATE";
            } else if (i5 == 7000) {
                str2 = "ERROR_CODE_VIDEO_FRAME_PROCESSOR_INIT_FAILED";
            } else if (i5 != 7001) {
                switch (i5) {
                    case -110:
                        str2 = "ERROR_CODE_CONTENT_ALREADY_PLAYING";
                        break;
                    case -109:
                        str2 = "ERROR_CODE_END_OF_PLAYLIST";
                        break;
                    case -108:
                        str2 = "ERROR_CODE_SETUP_REQUIRED";
                        break;
                    case -107:
                        str2 = "ERROR_CODE_SKIP_LIMIT_REACHED";
                        break;
                    case -106:
                        str2 = "ERROR_CODE_NOT_AVAILABLE_IN_REGION";
                        break;
                    case -105:
                        str2 = "ERROR_CODE_PARENTAL_CONTROL_RESTRICTED";
                        break;
                    case -104:
                        str2 = "ERROR_CODE_CONCURRENT_STREAM_LIMIT";
                        break;
                    case -103:
                        str2 = "ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED";
                        break;
                    case -102:
                        str2 = "ERROR_CODE_AUTHENTICATION_EXPIRED";
                        break;
                    default:
                        switch (i5) {
                            case 1000:
                                str2 = "ERROR_CODE_UNSPECIFIED";
                                break;
                            case 1001:
                                str2 = "ERROR_CODE_REMOTE_ERROR";
                                break;
                            case 1002:
                                str2 = "ERROR_CODE_BEHIND_LIVE_WINDOW";
                                break;
                            case 1003:
                                str2 = "ERROR_CODE_TIMEOUT";
                                break;
                            case 1004:
                                str2 = "ERROR_CODE_FAILED_RUNTIME_CHECK";
                                break;
                            default:
                                switch (i5) {
                                    case 2000:
                                        str2 = "ERROR_CODE_IO_UNSPECIFIED";
                                        break;
                                    case 2001:
                                        str2 = "ERROR_CODE_IO_NETWORK_CONNECTION_FAILED";
                                        break;
                                    case 2002:
                                        str2 = "ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT";
                                        break;
                                    case 2003:
                                        str2 = "ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE";
                                        break;
                                    case 2004:
                                        str2 = "ERROR_CODE_IO_BAD_HTTP_STATUS";
                                        break;
                                    case 2005:
                                        str2 = "ERROR_CODE_IO_FILE_NOT_FOUND";
                                        break;
                                    case 2006:
                                        str2 = "ERROR_CODE_IO_NO_PERMISSION";
                                        break;
                                    case 2007:
                                        str2 = "ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED";
                                        break;
                                    case 2008:
                                        str2 = "ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE";
                                        break;
                                    default:
                                        switch (i5) {
                                            case 3001:
                                                str2 = "ERROR_CODE_PARSING_CONTAINER_MALFORMED";
                                                break;
                                            case 3002:
                                                str2 = "ERROR_CODE_PARSING_MANIFEST_MALFORMED";
                                                break;
                                            case 3003:
                                                str2 = "ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED";
                                                break;
                                            case 3004:
                                                str2 = "ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED";
                                                break;
                                            default:
                                                switch (i5) {
                                                    case 4001:
                                                        str2 = "ERROR_CODE_DECODER_INIT_FAILED";
                                                        break;
                                                    case 4002:
                                                        str2 = "ERROR_CODE_DECODER_QUERY_FAILED";
                                                        break;
                                                    case 4003:
                                                        str2 = "ERROR_CODE_DECODING_FAILED";
                                                        break;
                                                    case 4004:
                                                        str2 = "ERROR_CODE_DECODING_FORMAT_EXCEEDS_CAPABILITIES";
                                                        break;
                                                    case 4005:
                                                        str2 = "ERROR_CODE_DECODING_FORMAT_UNSUPPORTED";
                                                        break;
                                                    case 4006:
                                                        str2 = "ERROR_CODE_DECODING_RESOURCES_RECLAIMED";
                                                        break;
                                                    default:
                                                        switch (i5) {
                                                            case 5001:
                                                                str2 = "ERROR_CODE_AUDIO_TRACK_INIT_FAILED";
                                                                break;
                                                            case 5002:
                                                                str2 = "ERROR_CODE_AUDIO_TRACK_WRITE_FAILED";
                                                                break;
                                                            case 5003:
                                                                str2 = "ERROR_CODE_AUDIO_TRACK_OFFLOAD_WRITE_FAILED";
                                                                break;
                                                            case 5004:
                                                                str2 = "ERROR_CODE_AUDIO_TRACK_OFFLOAD_INIT_FAILED";
                                                                break;
                                                            default:
                                                                switch (i5) {
                                                                    case 6000:
                                                                        str2 = "ERROR_CODE_DRM_UNSPECIFIED";
                                                                        break;
                                                                    case 6001:
                                                                        str2 = "ERROR_CODE_DRM_SCHEME_UNSUPPORTED";
                                                                        break;
                                                                    case 6002:
                                                                        str2 = "ERROR_CODE_DRM_PROVISIONING_FAILED";
                                                                        break;
                                                                    case 6003:
                                                                        str2 = "ERROR_CODE_DRM_CONTENT_ERROR";
                                                                        break;
                                                                    case 6004:
                                                                        str2 = "ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED";
                                                                        break;
                                                                    case 6005:
                                                                        str2 = "ERROR_CODE_DRM_DISALLOWED_OPERATION";
                                                                        break;
                                                                    case 6006:
                                                                        str2 = "ERROR_CODE_DRM_SYSTEM_ERROR";
                                                                        break;
                                                                    case 6007:
                                                                        str2 = "ERROR_CODE_DRM_DEVICE_REVOKED";
                                                                        break;
                                                                    case 6008:
                                                                        str2 = "ERROR_CODE_DRM_LICENSE_EXPIRED";
                                                                        break;
                                                                    default:
                                                                        if (i5 < 1000000) {
                                                                            str2 = "invalid error code";
                                                                            break;
                                                                        } else {
                                                                            str2 = "custom error code";
                                                                            break;
                                                                        }
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                }
            } else {
                str2 = "ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED";
            }
            str3 = str2;
        }
        f5.f("《" + str + "》播放失败：" + str3);
        xVar.f10486E = xVar.f10486E + 1;
        if (!xVar.f10492d.getValue().getAutoNextOnError() || xVar.f10486E >= 4) {
            return;
        }
        PlaybackQueue c0850a = xVar.f10490b;
        if (c0850a.f10389f.M()) {
            c0850a.f10389f.G();
            c0850a.f10389f.b();
            c0850a.f10389f.f();
        }
    }

    @Override // u1.V
    public final void z(g0 g0Var, int i5) {
        C3.l.f(g0Var, "timeline");
        this.f10465n.q();
    }
}
