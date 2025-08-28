# Concurrent and Real-Time Programming Laboratory

A comprehensive collection of concurrent and parallel programming exercises demonstrating mastery of real-time systems, multithreading, and high-performance computing concepts. This repository showcases practical implementations of concurrent programming techniques using C/C++, POSIX threads, OpenMP, and real-time scheduling algorithms.

## 🎯 Project Overview

This repository contains laboratory work from a university-level Concurrent and Real-Time Programming course, featuring two main areas:

### 🔄 Concurrency and Real-Time Programming (`Concurrencia y TR/`)
- **Real-time periodic task scheduling** with priority-based FIFO scheduling
- **POSIX threads (pthreads)** implementation for concurrent execution
- **Response time analysis** and worst-case execution time (WCET) measurement
- **Elevator simulation** with concurrent passenger management
- **Synchronization primitives** (mutexes, condition variables, semaphores)

### ⚡ Parallel Programming (`Paralela/`)
- **OpenMP** parallel programming with work-sharing constructs
- **Multi-threaded matrix operations** with performance benchmarking
- **Thread pool management** and load balancing
- **Performance analysis** with execution time measurement
- **Scalability testing** across different thread configurations

## 🛠️ Technologies Used

- **Languages**: C, C++
- **Threading Libraries**: POSIX Threads (pthreads), OpenMP
- **Real-Time APIs**: POSIX Real-Time Extensions, clock_nanosleep()
- **Scheduling**: SCHED_FIFO, Rate Monotonic Scheduling
- **Development Tools**: GCC, Make, Bash scripting
- **Performance Analysis**: Custom benchmarking suites

## 📁 Project Structure

```
├── Concurrencia y TR/           # Real-Time Programming Exercises
│   ├── Practica 1/              # Basic threading and synchronization
│   ├── Practica 2/              # Concurrent drawing application
│   ├── Practica 3/              # Advanced synchronization patterns
│   ├── Practica 4/              # Resource scheduling algorithms
│   ├── Practica 5/              # Deadlock prevention and detection
│   ├── Practica 6/              # Real-time system analysis
│   ├── Practica 7/              # Periodic task implementation (MaRTE OS)
│   ├── Practica 8/              # Response time analysis
│   └── Practica 9/              # Advanced real-time scheduling
└── Paralela/                    # Parallel Programming Exercises
    ├── Ejemplos/                # OpenMP code examples and tutorials
    ├── Practica 1/              # Multi-threaded array operations
    ├── Practica 3/              # Parallel matrix multiplication
    └── Practica 4/              # Advanced parallel algorithms
```

## 🚀 Key Features & Implementations

### Real-Time Programming Highlights

- **Periodic Task Scheduler**: Implementation of rate-monotonic scheduling with configurable periods and priorities
- **Response Time Analysis**: Measurement and analysis of worst-case response times for real-time tasks
- **Thread Synchronization**: Producer-consumer patterns, reader-writer locks, and barrier synchronization
- **Priority Inheritance**: Implementation to prevent priority inversion in real-time systems

### Parallel Programming Highlights

- **OpenMP Parallelization**: Efficient parallel loops, sections, and reduction operations
- **Matrix Multiplication**: Optimized parallel implementation with performance benchmarking
- **Thread Pool Architecture**: Custom thread pool with work-stealing capabilities
- **Performance Metrics**: Comprehensive benchmarking with speedup and efficiency analysis

## 📊 Performance Results

The parallel programming exercises include detailed performance analysis:

- **Scalability Testing**: Performance evaluation from 1 to 8 threads
- **Efficiency Metrics**: Speedup ratios and parallel efficiency calculations
- **Workload Analysis**: Different problem sizes and computational complexities
- **Benchmarking Suite**: Automated testing with statistical analysis


### Compilation Examples
```bash
# Real-time programming (pthreads)
gcc -o periodic_scheduler periodica8.c -lpthread -lrt

# Parallel programming (OpenMP)
gcc -fopenmp -o matrix_multiplication matmul_p.c -lm

# C++ multithreading
g++ -std=c++11 -pthread -o thread_pool prac1.cc
```

### Running Real-Time Examples
```bash
# Periodic task scheduler
sudo ./periodic_scheduler  # Requires root for real-time priorities

# Matrix multiplication benchmark
./matrix_multiplication 1000 1000 4  # Size: 1000x1000, Threads: 4
```

## 💡 Learning Outcomes

This project demonstrates proficiency in:

- **Concurrent Programming**: Thread creation, synchronization, and communication
- **Real-Time Systems**: Scheduling algorithms, timing analysis, and deadline management
- **Parallel Computing**: Work distribution, load balancing, and performance optimization
- **System Programming**: Low-level system calls, memory management, and hardware interaction
- **Performance Engineering**: Benchmarking, profiling, and optimization techniques

## 🎓 Academic Context

These exercises were completed as part of a comprehensive concurrent programming curriculum, covering:

- Theoretical foundations of concurrent and parallel programming
- Real-time system design and implementation
- Performance analysis and optimization techniques
- Industry-standard tools and methodologies

## 📈 Professional Relevance

The skills demonstrated in this repository are directly applicable to:

- **Systems Programming**: Operating systems, device drivers, embedded systems
- **High-Performance Computing**: Scientific computing, data processing, financial modeling
- **Real-Time Applications**: Automotive systems, robotics, telecommunications
- **Server Development**: Web servers, database systems, distributed applications

---

*📝 Note: This is an academic project demonstrating concurrent programming concepts. All implementations are for educational purposes and follow university coursework guidelines.*
