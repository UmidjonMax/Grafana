package com.example.grafanaa.service;

import com.example.grafanaa.entity.*;
import com.example.grafanaa.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class Services {
    @Autowired
    private ATMStatusRepo atmStatusRepo;
    @Autowired
    private HUMORepo humoRepo;
    @Autowired
    private MasterCardsRepo masterCardsRepo;
    @Autowired
    private MPSSVBORepo mpssvboRepo;
    @Autowired
    private MPSSVFERepo mpssvfeRepo;
    @Autowired
    private NetStatRepo netStatRepo;
    @Autowired
    private SeEiFiRepo seEiFiRepo;
    @Autowired
    private statRepo statRepo;
    @Autowired
    private SVBO2Repo svbo2Repo;
    @Autowired
    private SVBO2NegBalanceRepo svbo2NegBalanceRepo;
    @Autowired
    private SVFMRepo svfmRepo;
    @Autowired
    private UspechRepo uspechRepo;
    @Autowired
    private VirtualCardsRepo virtualCardsRepo;
    @Autowired
    private TransactionsRepo transactionsRepo;

//    private LocalDateTime time = LocalDateTime.now();

    public void createATMStatus() {
        ATMStatus atmStatus = new ATMStatus();
        atmStatus.setClosed(rand());
        atmStatus.setOpen(rand());
        atmStatus.setClosedCommsProblem(rand());
        atmStatus.setClosedByATNDTN(rand());
        atmStatus.setClosedInSoft(rand());
        atmStatus.setClosedInSupMode(rand());
        atmStatus.setClosedOffline(rand());
        atmStatus.setClosedAndLocked(rand());
        atmStatusRepo.save(atmStatus);
    }

    public void createHUMO() {
        HUMO humo = new HUMO();
        humo.setFailed(rand());
        humo.setPassed(rand());
        humoRepo.save(humo);
    }

    public void createMasterCards() {
        MasterCards masterCards = new MasterCards();
        masterCards.setAllCards(rand());
        masterCards.setSuccess(rand());
        masterCards.setDate(LocalDateTime.now());
        masterCardsRepo.save(masterCards);
    }

    public void createMPSSVBO() {
        MPSSVBO mpssvbo = new MPSSVBO();
        mpssvbo.setNum1(smallRand());
        mpssvbo.setNum2(midRand());
        mpssvbo.setNum3(randSecs());
        mpssvbo.setDate(LocalDateTime.now());
        mpssvboRepo.save(mpssvbo);
    }

    public void createMPSSVFE() {
        MPSSVFE mpssvfe = new MPSSVFE();
        mpssvfe.setNum1(smallRand());
        mpssvfe.setNum2(midRand());
        mpssvfe.setNum3(randSecs());
        mpssvfe.setDate(LocalDateTime.now());
        mpssvfeRepo.save(mpssvfe);
    }

    public void createStat(){
        Stat stat = new Stat();
        stat.setNum(rand());
        stat.setNum2(bigRand());
        stat.setDate(LocalDateTime.now());
        statRepo.save(stat);
    }

    public void createSVBO2(){
        SVBO2 svbo2 = new SVBO2();
        svbo2.setNum1(smallRand());
        svbo2.setNum2(midRand());
        svbo2.setNum3(randSecs());
        svbo2.setDate(LocalDateTime.now());
        svbo2Repo.save(svbo2);
    }

    public void createSVFM(){
        SVFM svfm = new SVFM();
        svfm.setNum1(smallRand());
        svfm.setNum2(randSecs());
        svfm.setDate(LocalDateTime.now());
        svfmRepo.save(svfm);
    }

    public void createUspech(){
        Uspech uspech = new Uspech();
        uspech.setNum1(rand());
        uspech.setNum2(bigRand());
        uspech.setDate(LocalDateTime.now());
        uspechRepo.save(uspech);
    }

    public void createStatAlert(){
        Stat stat = new Stat();
        stat.setNum(800);
        stat.setNum2(bigRand());
        stat.setDate(LocalDateTime.now());
        statRepo.save(stat);
    }

    public void createTransactions(){
        Transactions transactions = new Transactions();
        transactions.setAllTransactions(4255);
        transactions.setFailedTransactions(387);
        transactions.setDate(LocalDateTime.now());
        transactionsRepo.save(transactions);
    }

    public void updateNetStat(){
        netStatRepo.updateNetStat(3, 1);
    }

    public void updateTimeouts(){
        netStatRepo.updateNetStatTimeout(3, 15);
    }

    public void updateMasterCards(){
        masterCardsRepo.updateMasterCards(35);
    }

    public void updateNegBalance(){
        svbo2NegBalanceRepo.updateNegBalance(850);
    }

    public void start(){
        int count = 0;
        updateNetStat();
        //updateTimeouts();
//        updateNegBalance();
//        updateMasterCards();
//        createStatAlert();
//        createTransactions();
//        while (count<500) {
////            time = DateGenerator.getNextDateTime();
//            createMPSSVBO();
//            createSVBO2();
//            createSVFM();
//            createStat();
//            createSVFM();
//            createUspech();
//            createMPSSVFE();
//            count++;
//            try {
//                Thread.sleep(2000);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        }
        }

    private static int rand() {
        return ThreadLocalRandom.current().nextInt(0, 1001); // 0–1000 oralig‘ida random
    }

    private static int midRand() {
        return ThreadLocalRandom.current().nextInt(50, 110); // 0–1000 oralig‘ida random
    }

    private static int smallRand() {
        return ThreadLocalRandom.current().nextInt(30, 60); // 0–1000 oralig‘ida random
    }

    private static int bigRand() {
        return ThreadLocalRandom.current().nextInt(1500, 3000); // 0–1000 oralig‘ida random
    }

    private static int randSecs() {
        return ThreadLocalRandom.current().nextInt(100, 200); // 0–1000 oralig‘ida random
    }
}
