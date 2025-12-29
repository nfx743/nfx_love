package com.example.Nfx.Repository;

import com.example.Nfx.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findBySenderLoveIdAndReceiverLoveId(String s, String r);
}