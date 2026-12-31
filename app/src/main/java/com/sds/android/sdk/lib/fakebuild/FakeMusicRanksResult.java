package com.sds.android.sdk.lib.fakebuild;

import com.sds.android.cloudapi.ttpod.data.MusicRank;
import com.sds.android.cloudapi.ttpod.result.MusicRanksResult;
import com.sds.android.sdk.lib.fakeentity.Itemlist;
import com.sds.android.sdk.lib.fakeentity.QQMusicSearchBean;
import com.sds.android.sdk.lib.util.JSONUtils;

import java.util.ArrayList;
import java.util.List;

public class FakeMusicRanksResult extends BaseFakeResult<MusicRanksResult> {

    private static final String[] RANK_SINGERS = {
            "周杰伦", "林俊杰", "邓紫棋", "薛之谦", "汪苏泷",
            "陈奕迅", "苏星婕", "蔡健雅", "张碧晨", "王源"
    };

    public static String getKeywordForRankId(int id) {
        String fromFindSong = FakeFindSongModuleResult.getKeywordForId(id);
        if (fromFindSong != null) {
            return fromFindSong;
        }
        int idx = id - 1001;
        if (idx >= 0 && idx < RANK_SINGERS.length) {
            return RANK_SINGERS[idx];
        }
        return "华语流行";
    }

    @Override
    public MusicRanksResult build() {
        MusicRanksResult musicRanksResult = new MusicRanksResult();
        musicRanksResult.setCode(1);
        musicRanksResult.setMessage("Success");
        musicRanksResult.setDataList(getHotSinger());
        musicRanksResult.setmTTL(60 * 1000);
        return musicRanksResult;
    }

    private ArrayList<MusicRank> getHotSinger() {
        ArrayList<MusicRank> musicRanks = new ArrayList<>();
        for (int i = 0; i < RANK_SINGERS.length; i++) {
            musicRanks.add(requestSingerData(1001 + i, RANK_SINGERS[i]));
        }
        return musicRanks;
    }

    private MusicRank requestSingerData(int rankId, String singer) {
        MusicRank musicRank = new MusicRank();
        musicRank.setId(rankId);
        musicRank.setmTitle(singer);
        ArrayList<MusicRank.SimpleSongInfo> simpleSongInfos = new ArrayList<>();

        try {
            String url = String.format("https://c.y.qq.com/splcloud/fcgi-bin/smartbox_new.fcg?key=%s", singer);
            String data = requestData(url);
            QQMusicSearchBean bean = data != null ? JSONUtils.fromJson(data, QQMusicSearchBean.class) : null;
            if (bean != null && bean.getData() != null && bean.getData().getSong() != null
                    && bean.getData().getSong().getItemlist() != null) {
                for (Itemlist song : bean.getData().getSong().getItemlist()) {
                    MusicRank.SimpleSongInfo info = new MusicRank.SimpleSongInfo();
                    info.setSongName(song.getName());
                    info.setSingerName(song.getSinger());
                    simpleSongInfos.add(info);
                }
            }
            if (bean != null && bean.getData() != null && bean.getData().getAlbum() != null
                    && bean.getData().getAlbum().getItemlist() != null
                    && !bean.getData().getAlbum().getItemlist().isEmpty()) {
                musicRank.setmPicUrl(bean.getData().getAlbum().getItemlist().get(0).getPic());
            }
        } catch (Exception ignored) {
        }

        // Fallback to iTunes Search API if QQ smartbox returned empty
        if (simpleSongInfos.isEmpty()) {
            List<OnlineMusicBridge.TrackInfo> tracks = OnlineMusicBridge.searchTracks(singer, 4);
            for (OnlineMusicBridge.TrackInfo t : tracks) {
                MusicRank.SimpleSongInfo info = new MusicRank.SimpleSongInfo();
                info.setSongName(t.songName);
                info.setSingerName(t.artistName);
                simpleSongInfos.add(info);
                if ((musicRank.getPicUrl() == null || musicRank.getPicUrl().isEmpty()) && t.artworkUrl != null) {
                    musicRank.setmPicUrl(t.artworkUrl);
                }
            }
        }
        musicRank.setSongList(simpleSongInfos);
        return musicRank;
    }
}
